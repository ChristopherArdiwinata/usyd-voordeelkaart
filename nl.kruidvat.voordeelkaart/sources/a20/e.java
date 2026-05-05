package a20;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NativeFontDirFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements b {
    @Override // a20.b
    public List<File> a() {
        ArrayList arrayList = new ArrayList();
        String[] strArrB = b();
        if (strArrB != null) {
            for (String str : strArrB) {
                File file = new File(str);
                try {
                    if (file.exists() && file.canRead()) {
                        arrayList.add(file);
                    }
                } catch (SecurityException unused) {
                }
            }
        }
        return arrayList;
    }

    protected abstract String[] b();
}
