package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import o4.e;
import o4.m;
import t2.o4;
import t2.t3;
import x5.TextStyle;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0001\u0018\u00002\u00020\u0001B\u008b\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b\u001b\u0010/R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b!\u00100\u001a\u0004\b#\u00101R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b\u001f\u00106R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b3\u00107\u001a\u0004\b*\u00108¨\u00069"}, d2 = {"Lv3/w7;", "", "Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", OTUXParamsKeys.OT_UX_TITLE, "Lx5/b4;", "titleTextStyle", "subtitle", "subtitleTextStyle", "Lo4/e$b;", "titleHorizontalAlignment", "navigationIcon", "Lkotlin/Function1;", "Lt2/t3;", "actions", "Ll6/i;", "expandedHeight", "Lt2/o4;", "windowInsets", "Lv3/hd;", "colors", "Lv3/md;", "scrollBehavior", "<init>", "(Lo4/m;Lz30/p;Lx5/b4;Lz30/p;Lx5/b4;Lo4/e$b;Lz30/p;Lz30/q;FLt2/o4;Lv3/hd;Lv3/md;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Lo4/m;", "d", "()Lo4/m;", "b", "Lz30/p;", "i", "()Lz30/p;", "c", "Lx5/b4;", "k", "()Lx5/b4;", "g", "e", "h", "f", "Lo4/e$b;", "j", "()Lo4/e$b;", "Lz30/q;", "()Lz30/q;", "F", "()F", "Lt2/o4;", "l", "()Lt2/o4;", "Lv3/hd;", "()Lv3/hd;", "Lv3/md;", "()Lv3/md;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3550w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m modifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC3901q, Integer, j0> title;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextStyle titleTextStyle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC3901q, Integer, j0> subtitle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextStyle subtitleTextStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e.b titleHorizontalAlignment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC3901q, Integer, j0> navigationIcon;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final q<t3, InterfaceC3901q, Integer, j0> actions;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final float expandedHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final o4 windowInsets;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final C3334hd colors;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3409md scrollBehavior;

    public /* synthetic */ C3550w7(m mVar, p pVar, TextStyle textStyle, p pVar2, TextStyle textStyle2, e.b bVar, p pVar3, q qVar, float f11, o4 o4Var, C3334hd c3334hd, InterfaceC3409md interfaceC3409md, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, pVar, textStyle, pVar2, textStyle2, bVar, pVar3, qVar, f11, o4Var, c3334hd, interfaceC3409md);
    }

    public final q<t3, InterfaceC3901q, Integer, j0> a() {
        return this.actions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C3334hd getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getExpandedHeight() {
        return this.expandedHeight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final m getModifier() {
        return this.modifier;
    }

    public final p<InterfaceC3901q, Integer, j0> e() {
        return this.navigationIcon;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC3409md getScrollBehavior() {
        return this.scrollBehavior;
    }

    public final p<InterfaceC3901q, Integer, j0> g() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextStyle getSubtitleTextStyle() {
        return this.subtitleTextStyle;
    }

    public final p<InterfaceC3901q, Integer, j0> i() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final e.b getTitleHorizontalAlignment() {
        return this.titleHorizontalAlignment;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextStyle getTitleTextStyle() {
        return this.titleTextStyle;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final o4 getWindowInsets() {
        return this.windowInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C3550w7(m mVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar, TextStyle textStyle, p<? super InterfaceC3901q, ? super Integer, j0> pVar2, TextStyle textStyle2, e.b bVar, p<? super InterfaceC3901q, ? super Integer, j0> pVar3, q<? super t3, ? super InterfaceC3901q, ? super Integer, j0> qVar, float f11, o4 o4Var, C3334hd c3334hd, InterfaceC3409md interfaceC3409md) {
        this.modifier = mVar;
        this.title = pVar;
        this.titleTextStyle = textStyle;
        this.subtitle = pVar2;
        this.subtitleTextStyle = textStyle2;
        this.titleHorizontalAlignment = bVar;
        this.navigationIcon = pVar3;
        this.actions = qVar;
        this.expandedHeight = f11;
        this.windowInsets = o4Var;
        this.colors = c3334hd;
        this.scrollBehavior = interfaceC3409md;
    }
}
