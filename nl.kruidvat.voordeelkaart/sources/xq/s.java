package xq;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static Object a(Class cls, String str, r... rVarArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return c(cls, "isIsolated", null, false, rVarArr);
    }

    public static Object b(String str, String str2, ClassLoader classLoader, r... rVarArr) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return c(classLoader.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", null, false, rVarArr);
    }

    private static Object c(Class cls, String str, Object obj, boolean z11, r... rVarArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        int length = rVarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i11 = 0; i11 < rVarArr.length; i11++) {
            r rVar = rVarArr[i11];
            rVar.getClass();
            clsArr[i11] = rVar.b();
            objArr[i11] = rVarArr[i11].c();
        }
        return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
    }
}
