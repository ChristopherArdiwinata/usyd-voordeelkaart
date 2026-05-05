package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.e;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u000b2\u00020\u0001:\u0004\r\u000b\u0013\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0003\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lt2/n0;", "", "<init>", "()V", "", "size", "Ll6/u;", "layoutDirection", "Ll5/s1;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILl6/u;Ll5/s1;I)I", "b", "(Ll5/s1;)Ljava/lang/Integer;", "", "c", "()Z", "isRelative", "d", "Lt2/n0$a;", "Lt2/n0$c;", "Lt2/n0$d;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lt2/n0$a;", "Lt2/n0;", "Lt2/e;", "alignmentLineProvider", "<init>", "(Lt2/e;)V", "Ll5/s1;", "placeable", "", "b", "(Ll5/s1;)Ljava/lang/Integer;", "size", "Ll6/u;", "layoutDirection", "beforeCrossAxisAlignmentLine", "a", "(ILl6/u;Ll5/s1;I)I", "Lt2/e;", "getAlignmentLineProvider", "()Lt2/e;", "", "c", "()Z", "isRelative", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a extends n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final e alignmentLineProvider;

        public a(e eVar) {
            super(null);
            this.alignmentLineProvider = eVar;
        }

        @Override // t2.n0
        public int a(int size, l6.u layoutDirection, AbstractC2444s1 placeable, int beforeCrossAxisAlignmentLine) {
            int iA = this.alignmentLineProvider.a(placeable);
            if (iA == Integer.MIN_VALUE) {
                return 0;
            }
            int i11 = beforeCrossAxisAlignmentLine - iA;
            return layoutDirection == l6.u.Rtl ? (size - placeable.getWidth()) - i11 : i11;
        }

        @Override // t2.n0
        public Integer b(AbstractC2444s1 placeable) {
            return Integer.valueOf(this.alignmentLineProvider.a(placeable));
        }

        @Override // t2.n0
        public boolean c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: t2.n0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lt2/n0$b;", "", "<init>", "()V", "Lt2/e;", "alignmentLineProvider", "Lt2/n0;", "a", "(Lt2/e;)Lt2/n0;", "Lo4/e$c;", "vertical", "c", "(Lo4/e$c;)Lt2/n0;", "Lo4/e$b;", "horizontal", "b", "(Lo4/e$b;)Lt2/n0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n0 a(e alignmentLineProvider) {
            return new a(alignmentLineProvider);
        }

        public final n0 b(e.b horizontal) {
            return new HorizontalCrossAxisAlignment(horizontal);
        }

        public final n0 c(e.c vertical) {
            return new VerticalCrossAxisAlignment(vertical);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: t2.n0$c, reason: from toString */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lt2/n0$c;", "Lt2/n0;", "Lo4/e$b;", "horizontal", "<init>", "(Lo4/e$b;)V", "", "size", "Ll6/u;", "layoutDirection", "Ll5/s1;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILl6/u;Ll5/s1;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lo4/e$b;", "getHorizontal", "()Lo4/e$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class HorizontalCrossAxisAlignment extends n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final e.b horizontal;

        public HorizontalCrossAxisAlignment(e.b bVar) {
            super(null);
            this.horizontal = bVar;
        }

        @Override // t2.n0
        public int a(int size, l6.u layoutDirection, AbstractC2444s1 placeable, int beforeCrossAxisAlignmentLine) {
            return this.horizontal.a(placeable.getWidth(), size, layoutDirection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HorizontalCrossAxisAlignment) && kotlin.jvm.internal.s.e(this.horizontal, ((HorizontalCrossAxisAlignment) other).horizontal);
        }

        public int hashCode() {
            return this.horizontal.hashCode();
        }

        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.horizontal + ')';
        }
    }

    /* JADX INFO: renamed from: t2.n0$d, reason: from toString */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lt2/n0$d;", "Lt2/n0;", "Lo4/e$c;", "vertical", "<init>", "(Lo4/e$c;)V", "", "size", "Ll6/u;", "layoutDirection", "Ll5/s1;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(ILl6/u;Ll5/s1;I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lo4/e$c;", "getVertical", "()Lo4/e$c;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final /* data */ class VerticalCrossAxisAlignment extends n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final e.c vertical;

        public VerticalCrossAxisAlignment(e.c cVar) {
            super(null);
            this.vertical = cVar;
        }

        @Override // t2.n0
        public int a(int size, l6.u layoutDirection, AbstractC2444s1 placeable, int beforeCrossAxisAlignmentLine) {
            return this.vertical.a(placeable.getHeight(), size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerticalCrossAxisAlignment) && kotlin.jvm.internal.s.e(this.vertical, ((VerticalCrossAxisAlignment) other).vertical);
        }

        public int hashCode() {
            return this.vertical.hashCode();
        }

        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.vertical + ')';
        }
    }

    public /* synthetic */ n0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(int size, l6.u layoutDirection, AbstractC2444s1 placeable, int beforeCrossAxisAlignmentLine);

    public Integer b(AbstractC2444s1 placeable) {
        return null;
    }

    public boolean c() {
        return false;
    }

    private n0() {
    }
}
