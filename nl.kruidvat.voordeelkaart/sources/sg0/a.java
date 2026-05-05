package sg0;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: sg0.a$a, reason: collision with other inner class name */
    static class C1055a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f69141a;

        C1055a(String str) {
            this.f69141a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return ClassLoader.getSystemClassLoader().loadClass(this.f69141a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Class a(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new C1055a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
