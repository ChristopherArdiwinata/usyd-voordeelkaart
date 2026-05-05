package t2;

import com.adyen.threeds2.R;
import kotlin.AbstractC2370a;
import kotlin.InterfaceC2464y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o4.m;
import t2.e;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lt2/v3;", "Ln5/t1;", "Lo4/m$c;", "<init>", "()V", "a", "b", "Lt2/v3$a;", "Lt2/v3$b;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class v3 extends m.c implements n5.t1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f70835p = m.c.f56071o;

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lt2/v3$a;", "Lt2/v3;", "Lkotlin/Function1;", "Ll5/y0;", "", "block", "<init>", "(Lz30/l;)V", "Ll6/e;", "", "parentData", "u", "(Ll6/e;Ljava/lang/Object;)Ljava/lang/Object;", "q", "Lz30/l;", "getBlock", "()Lz30/l;", "Z2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends v3 {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private z30.l<? super InterfaceC2464y0, Integer> block;

        public a(z30.l<? super InterfaceC2464y0, Integer> lVar) {
            super(null);
            this.block = lVar;
        }

        public final void Z2(z30.l<? super InterfaceC2464y0, Integer> lVar) {
            this.block = lVar;
        }

        @Override // n5.t1
        public Object u(l6.e eVar, Object obj) {
            RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
            if (rowColumnParentData == null) {
                rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
            }
            rowColumnParentData.e(n0.INSTANCE.a(new e.Block(this.block)));
            return rowColumnParentData;
        }
    }

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, d2 = {"Lt2/v3$b;", "Lt2/v3;", "Ll5/a;", "alignmentLine", "<init>", "(Ll5/a;)V", "Ll6/e;", "", "parentData", "u", "(Ll6/e;Ljava/lang/Object;)Ljava/lang/Object;", "q", "Ll5/a;", "getAlignmentLine", "()Ll5/a;", "Z2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends v3 {

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private AbstractC2370a alignmentLine;

        public b(AbstractC2370a abstractC2370a) {
            super(null);
            this.alignmentLine = abstractC2370a;
        }

        public final void Z2(AbstractC2370a abstractC2370a) {
            this.alignmentLine = abstractC2370a;
        }

        @Override // n5.t1
        public Object u(l6.e eVar, Object obj) {
            RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
            if (rowColumnParentData == null) {
                rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
            }
            rowColumnParentData.e(n0.INSTANCE.a(new e.Value(this.alignmentLine)));
            return rowColumnParentData;
        }
    }

    public /* synthetic */ v3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private v3() {
    }
}
