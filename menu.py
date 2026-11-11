# -*- coding: utf-8 -*-
import re, io
p = r"D:\edge\初始框架-双碳管理系统\初始框架-双碳管理系统\carbon\carbon.sql"
raw = io.open(p, encoding="utf-8", errors="ignore").read()
lines = [l for l in raw.splitlines() if l.startswith("INSERT INTO `sys_menu`")]
s = "\n".join(lines)
out = []
for mid in ["2700","2754","2755","2756","2757","2503","2504","2505","2506","2507","2508","2232"]:
    m = re.search(r"\(" + mid + r",.*?\)\)?", s)
    if m:
        out.append(m.group(0)[:300])
io.open("menu_extract.txt","w",encoding="utf-8").write("\n\n".join(out))
print(len(out))
