import pandas as pd
import zipfile
from pathlib import Path

print("🚀 Script started")

# --- File paths ---
CSV_PATH = "./ant-1.5.csv"     # CSV containing 'Path' and 'bug' columns
ZIP_PATH = "./ant-1.5.zip"     # The zip archive with source files
OUTPUT_DIR = Path("bug_files") # Output folder for extracted buggy files
LOG_FILE = "extract_log.txt"   # Optional log file to record results

# --- Step 1: Read CSV and filter buggy files ---
df = pd.read_csv(CSV_PATH)
bug_files = df[df["bug"] == 1]["Path"].tolist()

print(f"Found {len(bug_files)} buggy files to extract.")

# --- Step 2: Prepare output and log ---
OUTPUT_DIR.mkdir(parents=True, exist_ok=True)
log = []

# --- Step 3: Extract buggy files (flexible matching) ---
with zipfile.ZipFile(ZIP_PATH, "r") as z:
    zip_entries = z.namelist()

    for file_path in bug_files:
        # Try exact match first
        if file_path in zip_entries:
            z.extract(file_path, OUTPUT_DIR)
            msg = f"✅ Extracted: {file_path}"
            print(msg)
            log.append(msg)
            continue

        # Try suffix match if not found (handles extra folder prefixes)
        matches = [name for name in zip_entries if name.endswith(file_path)]
        if matches:
            z.extract(matches[0], OUTPUT_DIR)
            msg = f"✅ Extracted (by match): {matches[0]}"
            print(msg)
            log.append(msg)
        else:
            msg = f"⚠ File not found in zip: {file_path}"
            print(msg)
            log.append(msg)

# --- Step 4: Save a log file for reference ---
with open(LOG_FILE, "w", encoding="utf-8") as f:
    f.write("\n".join(log))

print(f"\n📄 Extraction complete! Log saved to {LOG_FILE}")
print(f"📁 Extracted files are available in: {OUTPUT_DIR.resolve()}")
