package kotlin;

import com.adyen.threeds2.R;
import i2.g2;
import i2.p;
import kotlin.Metadata;
import l6.o;
import l6.s;
import n5.z0;
import z30.a;

/* JADX INFO: renamed from: h2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b*\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R:\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R:\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010*\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b\u0013\u0010B\"\u0004\bC\u0010DR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lh2/y;", "Ln5/z0;", "Lh2/b0;", "Li2/g2;", "Lh2/x;", "transition", "Li2/g2$a;", "Ll6/s;", "Li2/p;", "sizeAnimation", "Ll6/o;", "offsetAnimation", "slideAnimation", "Lh2/c0;", "enter", "Lh2/e0;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Lh2/j0;", "graphicsLayerBlock", "<init>", "(Li2/g2;Li2/g2$a;Li2/g2$a;Li2/g2$a;Lh2/c0;Lh2/e0;Lz30/a;Lh2/j0;)V", "c", "()Lh2/b0;", "node", "Ll30/j0;", "g", "(Lh2/b0;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Li2/g2;", "getTransition", "()Li2/g2;", "e", "Li2/g2$a;", "getSizeAnimation", "()Li2/g2$a;", "setSizeAnimation", "(Li2/g2$a;)V", "f", "getOffsetAnimation", "setOffsetAnimation", "getSlideAnimation", "setSlideAnimation", "h", "Lh2/c0;", "getEnter", "()Lh2/c0;", "setEnter", "(Lh2/c0;)V", "i", "Lh2/e0;", "getExit", "()Lh2/e0;", "setExit", "(Lh2/e0;)V", "j", "Lz30/a;", "()Lz30/a;", "setEnabled", "(Lz30/a;)V", "k", "Lh2/j0;", "getGraphicsLayerBlock", "()Lh2/j0;", "setGraphicsLayerBlock", "(Lh2/j0;)V", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2254y extends z0<C2191b0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g2<EnumC2252x> transition;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<s, p> sizeAnimation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<o, p> offsetAnimation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private g2<EnumC2252x>.a<o, p> slideAnimation;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private AbstractC2194c0 enter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private AbstractC2200e0 exit;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a<Boolean> isEnabled;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2215j0 graphicsLayerBlock;

    public C2254y(g2<EnumC2252x> g2Var, g2<EnumC2252x>.a<s, p> aVar, g2<EnumC2252x>.a<o, p> aVar2, g2<EnumC2252x>.a<o, p> aVar3, AbstractC2194c0 abstractC2194c0, AbstractC2200e0 abstractC2200e0, a<Boolean> aVar4, InterfaceC2215j0 interfaceC2215j0) {
        this.transition = g2Var;
        this.sizeAnimation = aVar;
        this.offsetAnimation = aVar2;
        this.slideAnimation = aVar3;
        this.enter = abstractC2194c0;
        this.exit = abstractC2200e0;
        this.isEnabled = aVar4;
        this.graphicsLayerBlock = interfaceC2215j0;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2191b0 a() {
        return new C2191b0(this.transition, this.sizeAnimation, this.offsetAnimation, this.slideAnimation, this.enter, this.exit, this.isEnabled, this.graphicsLayerBlock);
    }

    public boolean equals(Object other) {
        if (!(other instanceof C2254y)) {
            return false;
        }
        C2254y c2254y = (C2254y) other;
        return kotlin.jvm.internal.s.e(c2254y.transition, this.transition) && kotlin.jvm.internal.s.e(c2254y.sizeAnimation, this.sizeAnimation) && kotlin.jvm.internal.s.e(c2254y.offsetAnimation, this.offsetAnimation) && kotlin.jvm.internal.s.e(c2254y.slideAnimation, this.slideAnimation) && kotlin.jvm.internal.s.e(c2254y.enter, this.enter) && kotlin.jvm.internal.s.e(c2254y.exit, this.exit) && c2254y.isEnabled == this.isEnabled && kotlin.jvm.internal.s.e(c2254y.graphicsLayerBlock, this.graphicsLayerBlock);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2191b0 node) {
        node.k3(this.transition);
        node.i3(this.sizeAnimation);
        node.h3(this.offsetAnimation);
        node.j3(this.slideAnimation);
        node.d3(this.enter);
        node.e3(this.exit);
        node.c3(this.isEnabled);
        node.f3(this.graphicsLayerBlock);
    }

    public int hashCode() {
        int iHashCode = this.transition.hashCode() * 31;
        g2<EnumC2252x>.a<s, p> aVar = this.sizeAnimation;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        g2<EnumC2252x>.a<o, p> aVar2 = this.offsetAnimation;
        int iHashCode3 = (iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31;
        g2<EnumC2252x>.a<o, p> aVar3 = this.slideAnimation;
        return ((((((((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31) + this.enter.hashCode()) * 31) + this.exit.hashCode()) * 31) + this.isEnabled.hashCode()) * 31) + this.graphicsLayerBlock.hashCode();
    }
}
