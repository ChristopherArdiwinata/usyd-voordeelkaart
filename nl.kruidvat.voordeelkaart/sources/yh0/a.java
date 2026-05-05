package yh0;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class a extends Provider implements rg0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f90788a = "BouncyCastle Post-Quantum Security Provider v1.81";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f90789b = "BCPQC";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f90790c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f90791d = {"SPHINCS", "LMS", "NH", "XMSS", "SPHINCSPlus", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "Kyber", "Dilithium", "NTRUPrime", "BIKE", "HQC", "Rainbow", "Mayo", "Snova"};

    /* JADX INFO: renamed from: yh0.a$a, reason: collision with other inner class name */
    class C1328a implements PrivilegedAction {
        C1328a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.e();
            return null;
        }
    }

    static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f90793a;

        b(String str) {
            this.f90793a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f90793a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public a() {
        super(f90789b, 1.81d, f90788a);
        AccessController.doPrivileged(new C1328a());
    }

    private void c(String str, String[] strArr) {
        for (int i11 = 0; i11 != strArr.length; i11++) {
            Class clsD = d(a.class, str + strArr[i11] + "$Mappings");
            if (clsD != null) {
                try {
                    ((tg0.a) clsD.newInstance()).a(this);
                } catch (Exception e11) {
                    throw new InternalError("cannot create instance of " + str + strArr[i11] + "$Mappings : " + e11);
                }
            }
        }
    }

    static Class d(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c("org.bouncycastle.pqc.jcajce.provider.", f90791d);
    }
}
