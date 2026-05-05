package kotlin;

import a5.d;
import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import w3.b2;
import w3.c2;
import w3.m1;
import z30.p;

/* JADX INFO: renamed from: v3.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3382l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3382l1 f78536a = new C3382l1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f78537b = m.c(984817901, false, a.f78538a);

    /* JADX INFO: renamed from: v3.l1$a */
    /* JADX INFO: compiled from: Snackbar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78538a = new a();

        a() {
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(984817901, i11, -1, "androidx.compose.material3.ComposableSingletons$SnackbarKt.lambda$984817901.<anonymous> (Snackbar.kt:226)");
            }
            d dVarA = m1.f82651a.a();
            b2.Companion companion = b2.INSTANCE;
            C3559x2.d(dVarA, c2.a(b2.a(C3357j6.f78349g), interfaceC3901q, 0), null, 0L, interfaceC3901q, 0, 12);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public final p<InterfaceC3901q, Integer, j0> a() {
        return f78537b;
    }
}
