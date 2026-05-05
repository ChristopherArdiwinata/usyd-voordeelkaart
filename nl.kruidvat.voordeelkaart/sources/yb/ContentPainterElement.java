package yb;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2414l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import lc.ImageRequest;
import n5.b2;
import n5.h0;
import n5.u;
import n5.z0;
import v4.s1;
import v4.y2;
import wb.s;
import xb.e;

/* JADX INFO: renamed from: yb.d, reason: from toString */
/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00104R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lyb/d;", "Ln5/z0;", "Lyb/e;", "Llc/f;", "request", "Lwb/s;", "imageLoader", "Lxb/c;", "modelEqualityDelegate", "Lkotlin/Function1;", "Lxb/e$c;", "transform", "Ll30/j0;", "onState", "Lv4/y2;", "filterQuality", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "", "clipToBounds", "Lxb/h;", "previewHandler", "", "contentDescription", "<init>", "(Llc/f;Lwb/s;Lxb/c;Lz30/l;Lz30/l;ILo4/e;Ll5/l;FLv4/s1;ZLxb/h;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Lyb/e;", "node", "g", "(Lyb/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Llc/f;", "e", "Lwb/s;", "f", "Lxb/c;", "Lz30/l;", "h", "i", "I", "j", "Lo4/e;", "k", "Ll5/l;", "l", "F", "m", "Lv4/s1;", "n", "Z", "o", "Lxb/h;", "p", "Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ContentPainterElement extends z0<e> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final s imageLoader;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final xb.c modelEqualityDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<e.c, e.c> transform;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<e.c, j0> onState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final int filterQuality;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final o4.e alignment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final InterfaceC2414l contentScale;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final float alpha;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final s1 colorFilter;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean clipToBounds;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final xb.h previewHandler;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final String contentDescription;

    public /* synthetic */ ContentPainterElement(ImageRequest imageRequest, s sVar, xb.c cVar, z30.l lVar, z30.l lVar2, int i11, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, xb.h hVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageRequest, sVar, cVar, lVar, lVar2, i11, eVar, interfaceC2414l, f11, s1Var, z11, hVar, str);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e a() {
        e.Input input = new e.Input(this.imageLoader, this.request, this.modelEqualityDelegate);
        xb.e eVar = new xb.e(input);
        eVar.J(this.transform);
        eVar.E(this.onState);
        eVar.B(this.contentScale);
        eVar.D(this.filterQuality);
        eVar.G(this.previewHandler);
        eVar.K(input);
        mc.i sizeResolver = this.request.getSizeResolver();
        return new e(eVar, this.alignment, this.contentScale, this.alpha, this.colorFilter, this.clipToBounds, this.contentDescription, sizeResolver instanceof xb.j ? (xb.j) sizeResolver : null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) other;
        return kotlin.jvm.internal.s.e(this.request, contentPainterElement.request) && kotlin.jvm.internal.s.e(this.imageLoader, contentPainterElement.imageLoader) && kotlin.jvm.internal.s.e(this.modelEqualityDelegate, contentPainterElement.modelEqualityDelegate) && kotlin.jvm.internal.s.e(this.transform, contentPainterElement.transform) && kotlin.jvm.internal.s.e(this.onState, contentPainterElement.onState) && y2.d(this.filterQuality, contentPainterElement.filterQuality) && kotlin.jvm.internal.s.e(this.alignment, contentPainterElement.alignment) && kotlin.jvm.internal.s.e(this.contentScale, contentPainterElement.contentScale) && Float.compare(this.alpha, contentPainterElement.alpha) == 0 && kotlin.jvm.internal.s.e(this.colorFilter, contentPainterElement.colorFilter) && this.clipToBounds == contentPainterElement.clipToBounds && kotlin.jvm.internal.s.e(this.previewHandler, contentPainterElement.previewHandler) && kotlin.jvm.internal.s.e(this.contentDescription, contentPainterElement.contentDescription);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(e node) {
        long intrinsicSize = node.getPainter().getIntrinsicSize();
        xb.j constraintSizeResolver = node.getConstraintSizeResolver();
        e.Input input = new e.Input(this.imageLoader, this.request, this.modelEqualityDelegate);
        xb.e painter = node.getPainter();
        painter.J(this.transform);
        painter.E(this.onState);
        painter.B(this.contentScale);
        painter.D(this.filterQuality);
        painter.G(this.previewHandler);
        painter.K(input);
        boolean zF = u4.k.f(intrinsicSize, painter.getIntrinsicSize());
        node.g3(this.alignment);
        mc.i sizeResolver = this.request.getSizeResolver();
        node.i3(sizeResolver instanceof xb.j ? (xb.j) sizeResolver : null);
        node.k3(this.contentScale);
        node.g(this.alpha);
        node.f(this.colorFilter);
        node.h3(this.clipToBounds);
        if (!kotlin.jvm.internal.s.e(node.getContentDescription(), this.contentDescription)) {
            node.j3(this.contentDescription);
            b2.b(node);
        }
        boolean zE = kotlin.jvm.internal.s.e(constraintSizeResolver, node.getConstraintSizeResolver());
        if (!zF || !zE) {
            h0.b(node);
        }
        u.a(node);
    }

    public int hashCode() {
        int iHashCode = ((((((this.request.hashCode() * 31) + this.imageLoader.hashCode()) * 31) + this.modelEqualityDelegate.hashCode()) * 31) + this.transform.hashCode()) * 31;
        z30.l<e.c, j0> lVar = this.onState;
        int iHashCode2 = (((((((((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31) + y2.e(this.filterQuality)) * 31) + this.alignment.hashCode()) * 31) + this.contentScale.hashCode()) * 31) + Float.hashCode(this.alpha)) * 31;
        s1 s1Var = this.colorFilter;
        int iHashCode3 = (((iHashCode2 + (s1Var == null ? 0 : s1Var.hashCode())) * 31) + Boolean.hashCode(this.clipToBounds)) * 31;
        xb.h hVar = this.previewHandler;
        int iHashCode4 = (iHashCode3 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ContentPainterElement(request=" + this.request + ", imageLoader=" + this.imageLoader + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ", transform=" + this.transform + ", onState=" + this.onState + ", filterQuality=" + y2.f(this.filterQuality) + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ", clipToBounds=" + this.clipToBounds + ", previewHandler=" + this.previewHandler + ", contentDescription=" + this.contentDescription + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ContentPainterElement(ImageRequest imageRequest, s sVar, xb.c cVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, int i11, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, s1 s1Var, boolean z11, xb.h hVar, String str) {
        this.request = imageRequest;
        this.imageLoader = sVar;
        this.modelEqualityDelegate = cVar;
        this.transform = lVar;
        this.onState = lVar2;
        this.filterQuality = i11;
        this.alignment = eVar;
        this.contentScale = interfaceC2414l;
        this.alpha = f11;
        this.colorFilter = s1Var;
        this.clipToBounds = z11;
        this.previewHandler = hVar;
        this.contentDescription = str;
    }
}
