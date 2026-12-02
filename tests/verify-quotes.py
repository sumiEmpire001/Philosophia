import json, sys, re, unicodedata, zipfile
from collections import Counter
path = sys.argv[1]
if path.endswith('.apk'):
    with zipfile.ZipFile(path) as z:
        rows = json.loads(z.read('assets/quotes.json'))
else:
    with open(path, encoding='utf-8') as f: rows = json.load(f)
def norm(s):
    return ' '.join(re.findall(r'\w+', ''.join(c for c in unicodedata.normalize('NFKD',s).casefold() if not unicodedata.combining(c))))
assert len(rows)==1000, len(rows)
assert len({norm(x['q']) for x in rows})==1000
authors=Counter(x['a'] for x in rows)
assert 20 <= len(authors) <= 30, authors
for x in rows:
    for k in ('q','a','dates','school','work','url','origin','bio','meaning','blank'):
        assert isinstance(x[k],str) and x[k].strip(), (k,x)
    assert x['blank'].casefold() in x['q'].casefold(), x
assert len({norm(x['blank']) for x in rows}) >= 4
print(f'PASS: {len(rows)} distinct quotes, {len(authors)} authors, required fields and quiz blanks valid')
print(dict(authors))
