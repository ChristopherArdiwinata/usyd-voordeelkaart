package ij0;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: KoinApplication.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\")\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\t0\b8\u0006¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\")\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\b8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\r¨\u0006\u0015"}, d2 = {"Ljj0/a;", "j", "()Ljj0/a;", "Lxj0/a;", "k", "()Lxj0/a;", "i", "(Lz3/q;I)Lxj0/a;", "Lz3/l3;", "Lij0/a;", "a", "Lz3/l3;", "getLocalKoinApplication", "()Lz3/l3;", "getLocalKoinApplication$annotations", "()V", "LocalKoinApplication", "b", "getLocalKoinScope", "getLocalKoinScope$annotations", "LocalKoinScope", "koin-compose_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<a<jj0.a>> f38551a = C3881n0.h(null, new z30.a() { // from class: ij0.b
        @Override // z30.a
        public final Object invoke() {
            return f.e();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC3870l3<a<xj0.a>> f38552b = C3881n0.h(null, new z30.a() { // from class: ij0.c
        @Override // z30.a
        public final Object invoke() {
            return f.g();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final a e() {
        return new a(j(), new z30.a() { // from class: ij0.e
            @Override // z30.a
            public final Object invoke() {
                return f.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jj0.a f() {
        return j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a g() {
        return new a(k(), new z30.a() { // from class: ij0.d
            @Override // z30.a
            public final Object invoke() {
                return f.h();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xj0.a h() {
        return k();
    }

    public static final xj0.a i(InterfaceC3901q interfaceC3901q, int i11) {
        xj0.a aVar;
        interfaceC3901q.Y(1668867238);
        if (C3804c0.m()) {
            C3804c0.q(1668867238, i11, -1, "org.koin.compose.currentKoinScope (KoinApplication.kt:81)");
        }
        try {
            AbstractC3870l3<a<xj0.a>> abstractC3870l3 = f38552b;
            aVar = (xj0.a) ((a) interfaceC3901q.Q(abstractC3870l3)).a();
            if (aVar.get_closed()) {
                xj0.a aVar2 = (xj0.a) ((a) interfaceC3901q.Q(abstractC3870l3)).b();
                if (aVar2 == null) {
                    throw new IllegalStateException(("Can't get Koin scope. Scope '" + aVar + "' is closed").toString());
                }
                aVar = aVar2;
            }
        } catch (Exception e11) {
            aVar = (xj0.a) ((a) interfaceC3901q.Q(f38552b)).b();
            if (aVar == null) {
                throw new IllegalStateException(("Can't get Koin scope due to error: " + e11).toString());
            }
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return aVar;
    }

    private static final jj0.a j() {
        return ck0.a.f13104a.a();
    }

    private static final xj0.a k() {
        return ck0.a.f13104a.a().getScopeRegistry().getRootScope();
    }
}
