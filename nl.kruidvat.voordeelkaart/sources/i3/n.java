package i3;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n5.z0;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001e\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR,\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f¨\u0006!"}, d2 = {"Li3/n;", "Ln5/z0;", "Li3/q;", "Li3/s;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onShow", "onHide", "Ll5/a0;", "Lu4/g;", "computeContentBounds", "<init>", "(Li3/s;Lz30/l;Lz30/l;Lz30/l;)V", "c", "()Li3/q;", "node", "g", "(Li3/q;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Li3/s;", "e", "Lz30/l;", "f", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class n extends z0<q> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final s requester;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Continuation<? super j0>, Object> onShow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Continuation<? super j0>, Object> onHide;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<InterfaceC2371a0, u4.g> computeContentBounds;

    /* JADX WARN: Multi-variable type inference failed */
    public n(s sVar, z30.l<? super Continuation<? super j0>, ? extends Object> lVar, z30.l<? super Continuation<? super j0>, ? extends Object> lVar2, z30.l<? super InterfaceC2371a0, u4.g> lVar3) {
        this.requester = sVar;
        this.onShow = lVar;
        this.onHide = lVar2;
        this.computeContentBounds = lVar3;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public q a() {
        return new q(this.requester, this.onShow, this.onHide, this.computeContentBounds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof n)) {
            return false;
        }
        n nVar = (n) other;
        return this.requester == nVar.requester && this.onShow == nVar.onShow && this.onHide == nVar.onHide && this.computeContentBounds == nVar.computeContentBounds;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(q node) {
        node.p3(this.requester);
        node.n3(this.onShow);
        node.m3(this.onHide);
        node.l3(this.computeContentBounds);
    }

    public int hashCode() {
        int iHashCode = this.requester.hashCode() * 31;
        z30.l<Continuation<? super j0>, Object> lVar = this.onShow;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        z30.l<Continuation<? super j0>, Object> lVar2 = this.onHide;
        return ((iHashCode2 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31) + this.computeContentBounds.hashCode();
    }
}
