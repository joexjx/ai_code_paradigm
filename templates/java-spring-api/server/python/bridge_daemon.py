import contextlib
import importlib
import json
import sys
import traceback
from pathlib import Path


def safe_name(value: str) -> bool:
    return value.replace("_", "").isalnum() and not value[0].isdigit()


def handle_request(request: dict) -> dict:
    request_id = request.get("id")
    module_name = request.get("module")
    function_name = request.get("function", "handle")
    payload = request.get("payload") or {}

    try:
        if not safe_name(module_name) or not safe_name(function_name):
            raise ValueError("module and function must be safe Python identifiers")

        module = importlib.import_module(module_name)
        function = getattr(module, function_name)
        # Keep stdout reserved for JSON protocol. User script prints go to stderr.
        with contextlib.redirect_stdout(sys.stderr):
            data = function(payload)
        return {"id": request_id, "success": True, "data": data}
    except Exception:
        return {"id": request_id, "success": False, "error": traceback.format_exc()}


def main() -> int:
    if len(sys.argv) != 2:
        print(json.dumps({"id": None, "success": False, "error": "usage: bridge_daemon.py <scripts_dir>"}), flush=True)
        return 2

    scripts_dir = Path(sys.argv[1]).resolve()
    if not scripts_dir.is_dir():
        print(json.dumps({"id": None, "success": False, "error": f"scripts_dir not found: {scripts_dir}"}), flush=True)
        return 2

    sys.path.insert(0, str(scripts_dir))

    for line in sys.stdin:
        line = line.strip()
        if not line:
            continue
        try:
            request = json.loads(line)
            response = handle_request(request)
        except Exception:
            response = {"id": None, "success": False, "error": traceback.format_exc()}
        print(json.dumps(response, ensure_ascii=False), flush=True)

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
