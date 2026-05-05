package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: renamed from: ix.g2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ReattachClickListeners.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "a", "(Lz3/q;I)Lz30/a;", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2285g2 {

    /* JADX INFO: renamed from: ix.g2$a */
    /* JADX INFO: compiled from: ReattachClickListeners.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2341z f40166b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2341z c2341z) {
            super(0);
            this.f40166b = c2341z;
        }

        public final void a() {
            this.f40166b.H();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public static final z30.a<j0> a(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(1516905133);
        if (C3804c0.m()) {
            C3804c0.q(1516905133, i11, -1, "com.google.maps.android.compose.rememberReattachClickListenersHandle (ReattachClickListeners.kt:16)");
        }
        InterfaceC3810d<?> interfaceC3810dL = interfaceC3901q.l();
        s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        C2341z c2341z = (C2341z) interfaceC3810dL;
        interfaceC3901q.D(-1739785230);
        boolean zX = interfaceC3901q.X(c2341z);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(c2341z);
            interfaceC3901q.w(objE);
        }
        z30.a<j0> aVar = (z30.a) objE;
        interfaceC3901q.W();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return aVar;
    }
}
