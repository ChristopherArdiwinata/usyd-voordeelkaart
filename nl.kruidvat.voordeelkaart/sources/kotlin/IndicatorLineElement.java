package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.i;
import n5.z0;
import r2.k;
import v4.e4;

/* JADX INFO: renamed from: v3.y2, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b\u0005\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104¨\u00067"}, d2 = {"Lv3/y2;", "Ln5/z0;", "Lv3/b3;", "", "enabled", "isError", "Lr2/k;", "interactionSource", "Lv3/ob;", "colors", "Lv4/e4;", "textFieldShape", "Ll6/i;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "<init>", "(ZZLr2/k;Lv3/ob;Lv4/e4;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Lv3/b3;", "node", "Ll30/j0;", "g", "(Lv3/b3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", "getEnabled", "()Z", "e", "f", "Lr2/k;", "getInteractionSource", "()Lr2/k;", "Lv3/ob;", "getColors", "()Lv3/ob;", "h", "Lv4/e4;", "getTextFieldShape", "()Lv4/e4;", "i", "F", "getFocusedIndicatorLineThickness-D9Ej5fM", "()F", "j", "getUnfocusedIndicatorLineThickness-D9Ej5fM", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class IndicatorLineElement extends z0<C3234b3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isError;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final k interactionSource;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final C3437ob colors;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final e4 textFieldShape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final float focusedIndicatorLineThickness;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final float unfocusedIndicatorLineThickness;

    public /* synthetic */ IndicatorLineElement(boolean z11, boolean z12, k kVar, C3437ob c3437ob, e4 e4Var, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, kVar, c3437ob, e4Var, f11, f12);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3234b3 a() {
        return new C3234b3(this.enabled, this.isError, this.interactionSource, this.colors, this.textFieldShape, this.focusedIndicatorLineThickness, this.unfocusedIndicatorLineThickness, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndicatorLineElement)) {
            return false;
        }
        IndicatorLineElement indicatorLineElement = (IndicatorLineElement) other;
        return this.enabled == indicatorLineElement.enabled && this.isError == indicatorLineElement.isError && s.e(this.interactionSource, indicatorLineElement.interactionSource) && s.e(this.colors, indicatorLineElement.colors) && s.e(this.textFieldShape, indicatorLineElement.textFieldShape) && i.l(this.focusedIndicatorLineThickness, indicatorLineElement.focusedIndicatorLineThickness) && i.l(this.unfocusedIndicatorLineThickness, indicatorLineElement.unfocusedIndicatorLineThickness);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C3234b3 node) {
        node.z3(this.enabled, this.isError, this.interactionSource, this.colors, this.textFieldShape, this.focusedIndicatorLineThickness, this.unfocusedIndicatorLineThickness);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.isError)) * 31) + this.interactionSource.hashCode()) * 31;
        C3437ob c3437ob = this.colors;
        int iHashCode2 = (iHashCode + (c3437ob == null ? 0 : c3437ob.hashCode())) * 31;
        e4 e4Var = this.textFieldShape;
        return ((((iHashCode2 + (e4Var != null ? e4Var.hashCode() : 0)) * 31) + i.m(this.focusedIndicatorLineThickness)) * 31) + i.m(this.unfocusedIndicatorLineThickness);
    }

    public String toString() {
        return "IndicatorLineElement(enabled=" + this.enabled + ", isError=" + this.isError + ", interactionSource=" + this.interactionSource + ", colors=" + this.colors + ", textFieldShape=" + this.textFieldShape + ", focusedIndicatorLineThickness=" + ((Object) i.n(this.focusedIndicatorLineThickness)) + ", unfocusedIndicatorLineThickness=" + ((Object) i.n(this.unfocusedIndicatorLineThickness)) + ')';
    }

    private IndicatorLineElement(boolean z11, boolean z12, k kVar, C3437ob c3437ob, e4 e4Var, float f11, float f12) {
        this.enabled = z11;
        this.isError = z12;
        this.interactionSource = kVar;
        this.colors = c3437ob;
        this.textFieldShape = e4Var;
        this.focusedIndicatorLineThickness = f11;
        this.unfocusedIndicatorLineThickness = f12;
    }
}
