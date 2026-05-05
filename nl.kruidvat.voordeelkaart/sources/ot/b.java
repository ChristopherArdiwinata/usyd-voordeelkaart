package ot;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: compiled from: TinkFipsUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f59018a = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f59019b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ot.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TinkFipsUtil.java */
    public static abstract class EnumC0911b {
        private static final /* synthetic */ EnumC0911b[] $VALUES;
        public static final EnumC0911b ALGORITHM_NOT_FIPS;
        public static final EnumC0911b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: ot.b$b$a */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        enum a extends EnumC0911b {
            a(String str, int i11) {
                super(str, i11);
            }

            @Override // ot.b.EnumC0911b
            public boolean a() {
                return !b.c();
            }
        }

        /* JADX INFO: renamed from: ot.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        enum C0912b extends EnumC0911b {
            C0912b(String str, int i11) {
                super(str, i11);
            }

            @Override // ot.b.EnumC0911b
            public boolean a() {
                return !b.c() || b.b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C0912b c0912b = new C0912b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c0912b;
            $VALUES = new EnumC0911b[]{aVar, c0912b};
        }

        private EnumC0911b(String str, int i11) {
        }

        public static EnumC0911b valueOf(String str) {
            return (EnumC0911b) Enum.valueOf(EnumC0911b.class, str);
        }

        public static EnumC0911b[] values() {
            return (EnumC0911b[]) $VALUES.clone();
        }

        public abstract boolean a();
    }

    private b() {
    }

    static Boolean a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f59018a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        return ot.a.a() || f59019b.get();
    }
}
