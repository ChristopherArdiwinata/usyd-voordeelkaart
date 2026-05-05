package u0;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CameraSelectionOptimizer.java */
/* JADX INFO: loaded from: classes.dex */
class x2 {
    private static String a(v0.o0 o0Var, Integer num, List<String> list) throws CameraAccessExceptionCompat {
        if (num != null && list.contains(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2) && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) o0Var.c(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2).a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) o0Var.c("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
            }
        }
        return null;
    }

    static List<String> b(z zVar, b1.s sVar, List<String> list) throws InitializationException {
        String strA;
        try {
            ArrayList arrayList = new ArrayList();
            if (sVar == null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } else {
                try {
                    strA = a(zVar.a(), sVar.d(), list);
                } catch (IllegalStateException unused) {
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : list) {
                    if (!str.equals(strA)) {
                        arrayList2.add(zVar.h(str));
                    }
                }
                Iterator<b1.p> it2 = sVar.b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((i1.d0) it2.next()).f());
                }
            }
            return arrayList;
        } catch (CameraAccessExceptionCompat e11) {
            throw new InitializationException(z2.a(e11));
        } catch (CameraUnavailableException e12) {
            throw new InitializationException(e12);
        }
    }
}
