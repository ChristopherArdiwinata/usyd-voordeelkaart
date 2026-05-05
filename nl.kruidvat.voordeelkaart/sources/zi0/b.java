package zi0;

import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: Validate.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private b() {
    }

    public static void a(String str) {
        throw new ValidationException(str);
    }

    public static void b(boolean z11) {
        if (z11) {
            throw new ValidationException("Must be false");
        }
    }

    public static void c(boolean z11) {
        if (!z11) {
            throw new ValidationException("Must be true");
        }
    }

    public static void d(boolean z11, String str) {
        if (!z11) {
            throw new ValidationException(str);
        }
    }

    public static void e(Object[] objArr) {
        f(objArr, "Array must not contain any null objects");
    }

    public static void f(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new ValidationException(str);
            }
        }
    }

    public static void g(String str) {
        if (str == null || str.length() == 0) {
            throw new ValidationException("String must not be empty");
        }
    }

    public static void h(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(str2);
        }
    }

    public static void i(Object obj) {
        if (obj == null) {
            throw new ValidationException("Object must not be null");
        }
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(str);
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(String.format("The parameter '%s' must not be null.", str));
        }
    }

    public static void l(String str) {
        throw new IllegalStateException(str);
    }
}
