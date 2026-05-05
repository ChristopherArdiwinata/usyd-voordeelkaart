package kotlin;

import kotlin.AbstractC1895y1;

/* JADX INFO: renamed from: e9.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1880t1 {
    public static /* synthetic */ AbstractC1895y1 a(AbstractC1895y1.Companion companion, String str, String str2) {
        if (str == null || !str.startsWith("java")) {
            return companion.a(str, str2);
        }
        try {
            return companion.a("j$" + str.substring(4), str2);
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof ClassNotFoundException) {
                return companion.a(str, str2);
            }
            throw e11;
        }
    }
}
