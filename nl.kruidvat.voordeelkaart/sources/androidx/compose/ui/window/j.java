package androidx.compose.ui.window;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5208a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f5209b = h4.m.c(210148896, false, a.f5210b);

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5210b = new a();

        a() {
            super(2);
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(210148896, i11, -1, "androidx.compose.ui.window.ComposableSingletons$AndroidDialog_androidKt.lambda$210148896.<anonymous> (AndroidDialog.android.kt:249)");
            }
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

    public final z30.p<InterfaceC3901q, Integer, j0> a() {
        return f5209b;
    }
}
