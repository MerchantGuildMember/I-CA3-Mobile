# smartBed Companion (Mobile Integration CA3)

A Jetpack Compose app for carers that talks to the smartBed FastAPI backend (the UDP project).
These are the steps to get it running on a fresh Windows machine.

## You need

- Android Studio, with an emulator (a Pixel on API 34 is the safest choice)
- Python 3.10 or newer
- Two repos:
  - this app: `git clone https://github.com/MerchantGuildMember/I-CA3-Mobile`
  - the backend: `git clone https://github.com/ElColillas69/SmartBed`

## 1. Start the backend (first time)

In PowerShell, inside `SmartBed\backend-fastapi`:

```powershell
python -m venv .venv
.venv\Scripts\Activate.ps1          # in cmd: .venv\Scripts\activate.bat
pip install -r requirements.txt
copy .env.example .env
python -c "import secrets; print(secrets.token_hex(32))"
```

Open `.env` and make these changes:
- Paste the printed value after `JWT_SECRET=`.
- Set `MQTT_HOST=` to empty. No broker is needed for the app.

Then:

```powershell
python seed.py --days 21 --demo-user   # 3 beds, 3 weeks of readings, carer@example.com / password123
fastapi dev app/main.py --host 0.0.0.0 --port 8000
```

Leave that window open. Check `http://localhost:8000/api/health` in a browser. It should say ok.

**After the first time**, you only need `.venv\Scripts\Activate.ps1` and the `fastapi dev ...` line.
(`simulate.py` needs an MQTT broker, so skip it. The seeded history is enough for the app.)

## 2. Connect the emulator to the backend

The emulator can't always reach the PC through 10.0.2.2, so tunnel the port with adb instead.
Start the emulator first, then run this in PowerShell:

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" reverse tcp:8000 tcp:8000
```

**Run it again after every emulator restart.** To test it, open `http://localhost:8000/api/health` in the emulator's Chrome.

## 3. Run the app

1. Open the `I-CA3-Mobile` folder in Android Studio and let Gradle sync.
2. Press Run.
3. Log in as `carer@example.com` / `password123`.

The base URL and the mock switch are at the top of `app/src/main/java/com/smartbed/data/AppContainer.kt`:

- `BASE_URL = "http://localhost:8000/"` (uses the adb reverse tunnel)
- `USE_MOCK = false` uses the real backend. Set it to `true` to run with hard-coded data and no backend at all, which is the demo fallback.

## If something breaks

| Symptom | Fix |
|---|---|
| `NOT NULL constraint failed: user.role` when seeding | An old database file. Delete `smartbed.db` and seed again. |
| `No time zone found with key Europe/Dublin` | Run `pip install -r requirements.txt` inside the venv. |
| App says "Can't reach server" / `Failed to connect` | The backend isn't running, or adb reverse wasn't run since the emulator started. |
| `CLEARTEXT communication not permitted` | `localhost` is missing from `res/xml/network_security_config.xml`. |
| "Wrong email or password" | Run the seed again with `--demo-user`. |
| "... is already running as process N" | End that process in Task Manager, or run `adb emu kill`, then start the emulator from Device Manager. |
| Gradle: "compiled with an incompatible version of Kotlin" | `kotlinx-serialization-json` must match Kotlin 2.2 (use 1.9.0). |
| `adb` not recognised | Use the full path shown in step 2. |
