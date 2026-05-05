package c50;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: JvmExtensionNodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements a50.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12299c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a50.f f12300d = new a50.f(o0.c(d.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b50.d f12301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12302b;

    /* JADX INFO: compiled from: JvmExtensionNodes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void a(String str) {
        this.f12302b = str;
    }

    public final void b(b50.d dVar) {
        this.f12301a = dVar;
    }

    @Override // a50.e
    public a50.f getType() {
        return f12300d;
    }
}
