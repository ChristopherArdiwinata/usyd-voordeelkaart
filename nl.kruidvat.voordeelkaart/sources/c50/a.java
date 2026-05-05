package c50;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import y40.s;

/* JADX INFO: compiled from: JvmExtensionNodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements a50.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0190a f12290e = new C0190a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a50.f f12291f = new a50.f(o0.c(a.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<s> f12292a = new ArrayList(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12295d;

    /* JADX INFO: renamed from: c50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JvmExtensionNodes.kt */
    public static final class C0190a {
        public /* synthetic */ C0190a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a50.f a() {
            return a.f12291f;
        }

        private C0190a() {
        }
    }

    public final List<s> b() {
        return this.f12292a;
    }

    public final void c(String str) {
        this.f12294c = str;
    }

    public final void d(int i11) {
        this.f12295d = i11;
    }

    public final void e(String str) {
        this.f12293b = str;
    }

    @Override // a50.e
    public a50.f getType() {
        return f12291f;
    }
}
