from pathlib import Path
import shutil, tempfile, subprocess
root=Path(__file__).resolve().parent.parent
with tempfile.TemporaryDirectory() as d:
    work=Path(d)/'www';shutil.copytree(root/'app/src/main/assets/www',work)
    shutil.copytree(root/'PRUEBAS/regresion_windows',work/'pruebas')
    for test in sorted((work/'pruebas').glob('*.js')):
        if 'MASTER_38' not in test.name: subprocess.run(['node',str(test)],cwd=work,check=True)
