package kotlin;

import com.adyen.threeds2.R;
import h5.PointerInputChange;
import h5.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: p2.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lp2/i0;", "", "<init>", "()V", "a", "c", "b", "d", "Lp2/i0$a;", "Lp2/i0$b;", "Lp2/i0$c;", "Lp2/i0$d;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
abstract class AbstractC2554i0 {

    /* JADX INFO: renamed from: p2.i0$a */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lp2/i0$a;", "Lp2/i0;", "Lp2/i0$a$a;", "awaitTouchSlop", "", "consumedOnInitial", "<init>", "(Lp2/i0$a$a;Z)V", "a", "Lp2/i0$a$a;", "()Lp2/i0$a$a;", "c", "(Lp2/i0$a$a;)V", "b", "Z", "()Z", "d", "(Z)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends AbstractC2554i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private EnumC0923a awaitTouchSlop;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean consumedOnInitial;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: p2.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Draggable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lp2/i0$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Yes", "No", "NotInitialized", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class EnumC0923a {
            private static final /* synthetic */ r30.a $ENTRIES;
            private static final /* synthetic */ EnumC0923a[] $VALUES;
            public static final EnumC0923a Yes = new EnumC0923a("Yes", 0);
            public static final EnumC0923a No = new EnumC0923a("No", 1);
            public static final EnumC0923a NotInitialized = new EnumC0923a("NotInitialized", 2);

            static {
                EnumC0923a[] enumC0923aArrA = a();
                $VALUES = enumC0923aArrA;
                $ENTRIES = r30.b.a(enumC0923aArrA);
            }

            private EnumC0923a(String str, int i11) {
            }

            private static final /* synthetic */ EnumC0923a[] a() {
                return new EnumC0923a[]{Yes, No, NotInitialized};
            }

            public static EnumC0923a valueOf(String str) {
                return (EnumC0923a) Enum.valueOf(EnumC0923a.class, str);
            }

            public static EnumC0923a[] values() {
                return (EnumC0923a[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EnumC0923a getAwaitTouchSlop() {
            return this.awaitTouchSlop;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getConsumedOnInitial() {
            return this.consumedOnInitial;
        }

        public final void c(EnumC0923a enumC0923a) {
            this.awaitTouchSlop = enumC0923a;
        }

        public final void d(boolean z11) {
            this.consumedOnInitial = z11;
        }

        public a(EnumC0923a enumC0923a, boolean z11) {
            super(null);
            this.awaitTouchSlop = enumC0923a;
            this.consumedOnInitial = z11;
        }

        public /* synthetic */ a(EnumC0923a enumC0923a, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? EnumC0923a.NotInitialized : enumC0923a, (i11 & 2) != 0 ? false : z11);
        }
    }

    /* JADX INFO: renamed from: p2.i0$b */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lp2/i0$b;", "Lp2/i0;", "Lh5/z;", "initialDown", "Lh5/y;", "pointerId", "Lp2/f3;", "touchSlopDetector", "<init>", "(Lh5/z;JLp2/f3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Lh5/z;", "()Lh5/z;", "c", "(Lh5/z;)V", "b", "J", "()J", "d", "(J)V", "Lp2/f3;", "getTouchSlopDetector", "()Lp2/f3;", "e", "(Lp2/f3;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends AbstractC2554i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private PointerInputChange initialDown;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long pointerId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private C2542f3 touchSlopDetector;

        public /* synthetic */ b(PointerInputChange pointerInputChange, long j11, C2542f3 c2542f3, DefaultConstructorMarker defaultConstructorMarker) {
            this(pointerInputChange, j11, c2542f3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PointerInputChange getInitialDown() {
            return this.initialDown;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getPointerId() {
            return this.pointerId;
        }

        public final void c(PointerInputChange pointerInputChange) {
            this.initialDown = pointerInputChange;
        }

        public final void d(long j11) {
            this.pointerId = j11;
        }

        public final void e(C2542f3 c2542f3) {
            this.touchSlopDetector = c2542f3;
        }

        private b(PointerInputChange pointerInputChange, long j11, C2542f3 c2542f3) {
            super(null);
            this.initialDown = pointerInputChange;
            this.pointerId = j11;
            this.touchSlopDetector = c2542f3;
        }

        public /* synthetic */ b(PointerInputChange pointerInputChange, long j11, C2542f3 c2542f3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : pointerInputChange, (i11 & 2) != 0 ? y.a(Long.MAX_VALUE) : j11, (i11 & 4) != 0 ? null : c2542f3, null);
        }
    }

    /* JADX INFO: renamed from: p2.i0$c */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lp2/i0$c;", "Lp2/i0;", "Lh5/z;", "initialDown", "Lh5/y;", "pointerId", "", "verifyConsumptionInFinalPass", "<init>", "(Lh5/z;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Lh5/z;", "()Lh5/z;", "d", "(Lh5/z;)V", "b", "J", "()J", "e", "(J)V", "c", "Z", "()Z", "f", "(Z)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends AbstractC2554i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private PointerInputChange initialDown;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private long pointerId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean verifyConsumptionInFinalPass;

        public /* synthetic */ c(PointerInputChange pointerInputChange, long j11, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
            this(pointerInputChange, j11, z11);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PointerInputChange getInitialDown() {
            return this.initialDown;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getPointerId() {
            return this.pointerId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getVerifyConsumptionInFinalPass() {
            return this.verifyConsumptionInFinalPass;
        }

        public final void d(PointerInputChange pointerInputChange) {
            this.initialDown = pointerInputChange;
        }

        public final void e(long j11) {
            this.pointerId = j11;
        }

        public final void f(boolean z11) {
            this.verifyConsumptionInFinalPass = z11;
        }

        private c(PointerInputChange pointerInputChange, long j11, boolean z11) {
            super(null);
            this.initialDown = pointerInputChange;
            this.pointerId = j11;
            this.verifyConsumptionInFinalPass = z11;
        }

        public /* synthetic */ c(PointerInputChange pointerInputChange, long j11, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : pointerInputChange, (i11 & 2) != 0 ? y.a(Long.MAX_VALUE) : j11, (i11 & 4) != 0 ? false : z11, null);
        }
    }

    /* JADX INFO: renamed from: p2.i0$d */
    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lp2/i0$d;", "Lp2/i0;", "Lh5/y;", "pointerId", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "b", "(J)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends AbstractC2554i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long pointerId;

        public /* synthetic */ d(long j11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getPointerId() {
            return this.pointerId;
        }

        public final void b(long j11) {
            this.pointerId = j11;
        }

        private d(long j11) {
            super(null);
            this.pointerId = j11;
        }

        public /* synthetic */ d(long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? y.a(Long.MAX_VALUE) : j11, null);
        }
    }

    public /* synthetic */ AbstractC2554i0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC2554i0() {
    }
}
