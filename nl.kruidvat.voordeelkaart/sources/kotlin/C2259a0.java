package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ir.c;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: ix.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapClickListeners.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R(\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\t\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lix/a0;", "", i.f21760u, "Lix/l0;", "Lir/c;", "map", "Lkotlin/Function2;", "Ll30/j0;", "setter", "listener", "<init>", "(Lir/c;Lz30/p;Ljava/lang/Object;)V", "listenerOrNull", "b", "(Ljava/lang/Object;)V", "a", "()V", "d", "f", "Lir/c;", "Lz30/p;", "c", "Ljava/lang/Object;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2259a0<L> implements InterfaceC2300l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c map;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<c, L, j0> setter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final L listener;

    /* JADX WARN: Multi-variable type inference failed */
    public C2259a0(c map, p<? super c, ? super L, j0> setter, L listener) {
        s.i(map, "map");
        s.i(setter, "setter");
        s.i(listener, "listener");
        this.map = map;
        this.setter = setter;
        this.listener = listener;
    }

    private final void b(L listenerOrNull) {
        this.setter.invoke(this.map, listenerOrNull);
    }

    @Override // kotlin.InterfaceC2300l0
    public void a() {
        b(this.listener);
    }

    @Override // kotlin.InterfaceC2300l0
    public void d() {
        b(null);
    }

    @Override // kotlin.InterfaceC2300l0
    public void f() {
        b(null);
    }
}
