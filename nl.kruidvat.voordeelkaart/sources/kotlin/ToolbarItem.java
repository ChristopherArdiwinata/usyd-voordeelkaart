package kotlin;

import b6.FontWeight;
import b6.m;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z4.c;

/* JADX INFO: renamed from: tb0.jh, reason: from toString */
/* JADX INFO: compiled from: KVToolbar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\b\u0019\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)¨\u0006*"}, d2 = {"Ltb0/jh;", "", "Lz4/c;", "icon", "Lv4/r1;", "color", "", "contentDescription", "Lkotlin/Function0;", "Ll30/j0;", "action", "", "isRounded", "Ltb0/jh$a;", "leadingLabel", "<init>", "(Lz4/c;JLjava/lang/String;Lz30/a;ZLtb0/jh$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lz4/c;", "d", "()Lz4/c;", "b", "J", "()J", "c", "Ljava/lang/String;", "Lz30/a;", "()Lz30/a;", "e", "Z", "f", "()Z", "Ltb0/jh$a;", "()Ltb0/jh$a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ToolbarItem {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f72150g = c.f91912g;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final c icon;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long color;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String contentDescription;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final a<j0> action;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRounded;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Label leadingLabel;

    public /* synthetic */ ToolbarItem(c cVar, long j11, String str, a aVar, boolean z11, Label label, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j11, str, aVar, z11, label);
    }

    public final a<j0> a() {
        return this.action;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final c getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Label getLeadingLabel() {
        return this.leadingLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarItem)) {
            return false;
        }
        ToolbarItem toolbarItem = (ToolbarItem) other;
        return s.e(this.icon, toolbarItem.icon) && r1.p(this.color, toolbarItem.color) && s.e(this.contentDescription, toolbarItem.contentDescription) && s.e(this.action, toolbarItem.action) && this.isRounded == toolbarItem.isRounded && s.e(this.leadingLabel, toolbarItem.leadingLabel);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsRounded() {
        return this.isRounded;
    }

    public int hashCode() {
        int iHashCode = ((this.icon.hashCode() * 31) + r1.v(this.color)) * 31;
        String str = this.contentDescription;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.action.hashCode()) * 31) + Boolean.hashCode(this.isRounded)) * 31;
        Label label = this.leadingLabel;
        return iHashCode2 + (label != null ? label.hashCode() : 0);
    }

    public String toString() {
        return "ToolbarItem(icon=" + this.icon + ", color=" + r1.w(this.color) + ", contentDescription=" + this.contentDescription + ", action=" + this.action + ", isRounded=" + this.isRounded + ", leadingLabel=" + this.leadingLabel + ")";
    }

    private ToolbarItem(c icon, long j11, String str, a<j0> action, boolean z11, Label label) {
        s.i(icon, "icon");
        s.i(action, "action");
        this.icon = icon;
        this.color = j11;
        this.contentDescription = str;
        this.action = action;
        this.isRounded = z11;
        this.leadingLabel = label;
    }

    /* JADX INFO: renamed from: tb0.jh$a, reason: from toString */
    /* JADX INFO: compiled from: KVToolbar.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Ltb0/jh$a;", "", "", "text", "Lx5/b4;", "style", "<init>", "(Ljava/lang/String;Lx5/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lx5/b4;", "()Lx5/b4;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Label {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String text;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final TextStyle style;

        public Label(String text, TextStyle style) {
            s.i(text, "text");
            s.i(style, "style");
            this.text = text;
            this.style = style;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextStyle getStyle() {
            return this.style;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return s.e(this.text, label.text) && s.e(this.style, label.style);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.style.hashCode();
        }

        public String toString() {
            return "Label(text=" + this.text + ", style=" + this.style + ")";
        }

        public /* synthetic */ Label(String str, TextStyle textStyle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            TextStyle textStyle2;
            if ((i11 & 2) != 0) {
                long jG = x.g(13);
                long jG2 = x.g(19);
                m mVarB = ce0.c.b();
                textStyle2 = new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, mVarB, null, x.e(0.4d), null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16645976, null);
            } else {
                textStyle2 = textStyle;
            }
            this(str, textStyle2);
        }
    }

    public /* synthetic */ ToolbarItem(c cVar, long j11, String str, a aVar, boolean z11, Label label, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j11, str, aVar, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : label, null);
    }
}
