package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: BackwardsCompatNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Ln5/c;", "", "e", "(Ln5/c;)Z", "n5/d$a", "a", "Ln5/d$a;", "DetachedModifierLocalReadScope", "Lkotlin/Function1;", "Ll30/j0;", "b", "Lz30/l;", "onDrawCacheReadsChanged", "c", "updateModifierLocalConsumer", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f51129a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.l<n5.c, l30.j0> f51130b = b.f51132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z30.l<n5.c, l30.j0> f51131c = c.f51133b;

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n5/d$a", "Lm5/k;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements m5.k {
        a() {
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/c;", "it", "Ll30/j0;", "a", "(Ln5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<n5.c, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f51132b = new b();

        b() {
            super(1);
        }

        public final void a(n5.c cVar) {
            cVar.d3();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(n5.c cVar) {
            a(cVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/c;", "it", "Ll30/j0;", "a", "(Ln5/c;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<n5.c, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f51133b = new c();

        c() {
            super(1);
        }

        public final void a(n5.c cVar) {
            cVar.h3();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(n5.c cVar) {
            a(cVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(n5.c cVar) {
        m.c tail = k.q(cVar).getNodes().getTail();
        kotlin.jvm.internal.s.g(tail, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((e2) tail).getAttachHasBeenRun();
    }
}
