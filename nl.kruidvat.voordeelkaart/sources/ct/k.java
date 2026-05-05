package ct;

import java.util.Objects;

/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends f {
    public static boolean a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int b(Object... objArr) {
        return Objects.hash(objArr);
    }
}
