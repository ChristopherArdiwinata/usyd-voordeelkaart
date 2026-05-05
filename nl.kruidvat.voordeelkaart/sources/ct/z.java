package ct;

import com.google.common.base.VerifyException;

/* JADX INFO: compiled from: Verify.java */
/* JADX INFO: loaded from: classes4.dex */
public final class z {
    public static void a(boolean z11, String str, Object obj) {
        if (!z11) {
            throw new VerifyException(t.b(str, obj));
        }
    }
}
