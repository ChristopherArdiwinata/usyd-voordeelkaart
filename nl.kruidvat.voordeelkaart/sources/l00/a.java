package l00;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.i;

/* JADX INFO: compiled from: AccessibilityLimit.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Ll00/a;", "", "<init>", "()V", "Ll6/i;", "value", "a", "(FLz3/q;I)F", "b", "c", "Ll00/a$a;", "Ll00/a$b;", "Ll00/a$c;", "accessibility_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: l00.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: AccessibilityLimit.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ll00/a$a;", "Ll00/a;", "Ll6/i;", "maxValue", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "value", "a", "(FLz3/q;I)F", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getMaxValue-D9Ej5fM", "()F", "accessibility_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Max extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final float maxValue;

        public /* synthetic */ Max(float f11, DefaultConstructorMarker defaultConstructorMarker) {
            this(f11);
        }

        @Override // l00.a
        public float a(float f11, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(1554744304);
            if (C3804c0.m()) {
                C3804c0.q(1554744304, i11, -1, "com.ovolab.common.accessibility.utility.AccessibilityLimit.Max.limit (AccessibilityLimit.kt:35)");
            }
            float fA = super.a(i.j(Math.min(f11, this.maxValue)), interfaceC3901q, i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return fA;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Max) && i.l(this.maxValue, ((Max) other).maxValue);
        }

        public int hashCode() {
            return i.m(this.maxValue);
        }

        public String toString() {
            return "Max(maxValue=" + i.n(this.maxValue) + ")";
        }

        private Max(float f11) {
            super(null);
            this.maxValue = f11;
        }
    }

    /* JADX INFO: compiled from: AccessibilityLimit.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ll00/a$b;", "Ll00/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "accessibility_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f45672a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1396673072;
        }

        public String toString() {
            return "None";
        }
    }

    /* JADX INFO: renamed from: l00.a$c, reason: from toString */
    /* JADX INFO: compiled from: AccessibilityLimit.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ll00/a$c;", "Ll00/a;", "", "factor", "<init>", "(F)V", "Ll6/i;", "value", "a", "(FLz3/q;I)F", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getFactor", "()F", "accessibility_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ScreenWidth extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final float factor;

        public ScreenWidth(float f11) {
            super(null);
            this.factor = f11;
        }

        @Override // l00.a
        public float a(float f11, InterfaceC3901q interfaceC3901q, int i11) {
            interfaceC3901q.Y(-41423546);
            if (C3804c0.m()) {
                C3804c0.q(-41423546, i11, -1, "com.ovolab.common.accessibility.utility.AccessibilityLimit.ScreenWidth.limit (AccessibilityLimit.kt:19)");
            }
            float fJ = i.j(Math.min(f11, i.j(i.j(((Configuration) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.c())).screenWidthDp) * this.factor)));
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return fJ;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScreenWidth) && Float.compare(this.factor, ((ScreenWidth) other).factor) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.factor);
        }

        public String toString() {
            return "ScreenWidth(factor=" + this.factor + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public float a(float f11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1157587280);
        if (C3804c0.m()) {
            C3804c0.q(1157587280, i11, -1, "com.ovolab.common.accessibility.utility.AccessibilityLimit.limit (AccessibilityLimit.kt:13)");
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return f11;
    }

    private a() {
    }
}
