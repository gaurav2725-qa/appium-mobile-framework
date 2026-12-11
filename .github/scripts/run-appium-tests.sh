#!/usr/bin/env bash
set -euo pipefail

apk_path="$RUNNER_TEMP/ApiDemos-debug.apk"
appium_log="$RUNNER_TEMP/appium.log"

curl --fail --location --retry 3 --output "$apk_path" https://github.com/appium/android-apidemos/releases/download/v6.0.18/ApiDemos-debug.apk
adb install -r "$apk_path"

npm install --global appium@2.19.0
appium driver install uiautomator2@4.2.9
appium --address 127.0.0.1 --port 4723 >"$appium_log" 2>&1 &
appium_pid=$!
trap 'kill "$appium_pid" || true' EXIT

appium_ready=false
for attempt in $(seq 1 60); do
  if curl --silent --fail http://127.0.0.1:4723/status | jq -e '.value.ready' >/dev/null; then
    appium_ready=true
    break
  fi
  sleep 2
done

if [[ "$appium_ready" != true ]]; then
  cat "$appium_log"
  exit 1
fi

mvn --batch-mode --no-transfer-progress clean test
