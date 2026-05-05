package kotlin;

import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import e5.IndirectPointerInputChange;
import e5.c;
import e5.d;
import h5.m0;
import h5.p;
import h5.y;
import i5.g;
import java.util.List;
import kotlin.AbstractC2559j0;
import kotlin.C2375b0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.a0;
import n5.i;
import n5.k;
import u4.e;

/* JADX INFO: renamed from: p2.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010$\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J1\u00104\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00107\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00142\u0006\u00106\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010\u001aJ\u001d\u0010=\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0014¢\u0006\u0004\b?\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010RR\u0016\u0010V\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\\R\u0016\u0010^\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010UR\u0014\u0010`\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010_R\u0014\u0010b\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010aR\u0014\u0010d\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010cR\u0014\u0010f\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010e¨\u0006g"}, d2 = {"Lp2/k1;", "", "Lp2/s0;", "node", "<init>", "(Lp2/s0;)V", "Lp2/f3;", "o", "()Lp2/f3;", "Li5/g;", "p", "()Li5/g;", "Le5/f;", "initialDown", "Lh5/y;", "pointerId", "Lu4/e;", "initialTouchSlopPositionChange", "", "verifyConsumptionInFinalPass", "Ll30/j0;", "g", "(Le5/f;JJZ)V", "i", "(J)V", "e", "()V", "touchSlopDetector", "f", "(Le5/f;JLp2/f3;)V", "Le5/c;", "indirectPointerInputEvent", "Lh5/p;", "pass", "Lp2/k1$a$a;", "state", "n", "(Le5/c;Lh5/p;Lp2/k1$a$a;)V", "Lp2/k1$a$c;", "k", "(Le5/c;Lh5/p;Lp2/k1$a$c;)V", "Lp2/k1$a$b;", "j", "(Le5/c;Lh5/p;Lp2/k1$a$b;)V", "Lp2/k1$a$d;", "l", "(Le5/c;Lh5/p;Lp2/k1$a$d;)V", "down", "slopTriggerChange", "Le5/d;", "primaryDirectionalMotionAxis", "overSlopOffset", "t", "(Le5/f;Le5/f;Le5/d;J)V", "change", "dragAmount", "s", "(Le5/f;Le5/d;J)V", "u", "(Le5/f;Le5/d;)V", "r", "m", "(Le5/c;Lh5/p;)V", "q", "a", "Lp2/s0;", "getNode", "()Lp2/s0;", "b", "Lp2/k1$a$a;", "_awaitDownState", "c", "Lp2/k1$a$d;", "_draggingState", "d", "Lp2/k1$a$c;", "_awaitTouchSlopState", "Lp2/k1$a$b;", "_awaitGesturePickupState", "Lp2/k1$a;", "Lp2/k1$a;", "currentDragState", "Li5/g;", "velocityTracker", "h", "J", "previousPositionOnScreen", "Lp2/f3;", "Lp2/m1;", "Lp2/m1;", "touchSmooth", "Lp2/w1;", "Lp2/w1;", "offsetSmoother", "nodeOffset", "()Lp2/k1$a$a;", "awaitDownState", "()Lp2/k1$a$d;", "draggingState", "()Lp2/k1$a$c;", "awaitTouchSlopState", "()Lp2/k1$a$b;", "awaitGesturePickupState", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2565k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2597s0 node;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a.C0924a _awaitDownState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a.d _draggingState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a.c _awaitTouchSlopState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a.b _awaitGesturePickupState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a currentDragState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private g velocityTracker;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long previousPositionOnScreen;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private C2542f3 touchSlopDetector;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final C2574m1 touchSmooth;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final C2614w1 offsetSmoother;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long nodeOffset;

    /* JADX INFO: renamed from: p2.k1$a */
    /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lp2/k1$a;", "", "<init>", "()V", "a", "c", "b", "d", "Lp2/k1$a$a;", "Lp2/k1$a$b;", "Lp2/k1$a$c;", "Lp2/k1$a$d;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a {

        /* JADX INFO: renamed from: p2.k1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lp2/k1$a$a;", "Lp2/k1$a;", "Lp2/k1$a$a$a;", "awaitTouchSlop", "", "consumedOnInitial", "<init>", "(Lp2/k1$a$a$a;Z)V", "a", "Lp2/k1$a$a$a;", "()Lp2/k1$a$a$a;", "c", "(Lp2/k1$a$a$a;)V", "b", "Z", "()Z", "d", "(Z)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0924a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private EnumC0925a awaitTouchSlop;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private boolean consumedOnInitial;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: renamed from: p2.k1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lp2/k1$a$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Yes", "No", "NotInitialized", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class EnumC0925a {
                private static final /* synthetic */ r30.a $ENTRIES;
                private static final /* synthetic */ EnumC0925a[] $VALUES;
                public static final EnumC0925a Yes = new EnumC0925a("Yes", 0);
                public static final EnumC0925a No = new EnumC0925a("No", 1);
                public static final EnumC0925a NotInitialized = new EnumC0925a("NotInitialized", 2);

                static {
                    EnumC0925a[] enumC0925aArrA = a();
                    $VALUES = enumC0925aArrA;
                    $ENTRIES = r30.b.a(enumC0925aArrA);
                }

                private EnumC0925a(String str, int i11) {
                }

                private static final /* synthetic */ EnumC0925a[] a() {
                    return new EnumC0925a[]{Yes, No, NotInitialized};
                }

                public static EnumC0925a valueOf(String str) {
                    return (EnumC0925a) Enum.valueOf(EnumC0925a.class, str);
                }

                public static EnumC0925a[] values() {
                    return (EnumC0925a[]) $VALUES.clone();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0924a() {
                this(null, false, 3, 0 == true ? 1 : 0);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final EnumC0925a getAwaitTouchSlop() {
                return this.awaitTouchSlop;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getConsumedOnInitial() {
                return this.consumedOnInitial;
            }

            public final void c(EnumC0925a enumC0925a) {
                this.awaitTouchSlop = enumC0925a;
            }

            public final void d(boolean z11) {
                this.consumedOnInitial = z11;
            }

            public C0924a(EnumC0925a enumC0925a, boolean z11) {
                super(null);
                this.awaitTouchSlop = enumC0925a;
                this.consumedOnInitial = z11;
            }

            public /* synthetic */ C0924a(EnumC0925a enumC0925a, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? EnumC0925a.NotInitialized : enumC0925a, (i11 & 2) != 0 ? false : z11);
            }
        }

        /* JADX INFO: renamed from: p2.k1$a$b */
        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lp2/k1$a$b;", "Lp2/k1$a;", "Le5/f;", "initialDown", "Lh5/y;", "pointerId", "Lp2/f3;", "touchSlopDetector", "<init>", "(Le5/f;JLp2/f3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Le5/f;", "()Le5/f;", "c", "(Le5/f;)V", "b", "J", "()J", "d", "(J)V", "Lp2/f3;", "getTouchSlopDetector", "()Lp2/f3;", "e", "(Lp2/f3;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private IndirectPointerInputChange initialDown;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private long pointerId;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private C2542f3 touchSlopDetector;

            public /* synthetic */ b(IndirectPointerInputChange indirectPointerInputChange, long j11, C2542f3 c2542f3, DefaultConstructorMarker defaultConstructorMarker) {
                this(indirectPointerInputChange, j11, c2542f3);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final IndirectPointerInputChange getInitialDown() {
                return this.initialDown;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final long getPointerId() {
                return this.pointerId;
            }

            public final void c(IndirectPointerInputChange indirectPointerInputChange) {
                this.initialDown = indirectPointerInputChange;
            }

            public final void d(long j11) {
                this.pointerId = j11;
            }

            public final void e(C2542f3 c2542f3) {
                this.touchSlopDetector = c2542f3;
            }

            private b(IndirectPointerInputChange indirectPointerInputChange, long j11, C2542f3 c2542f3) {
                super(null);
                this.initialDown = indirectPointerInputChange;
                this.pointerId = j11;
                this.touchSlopDetector = c2542f3;
            }

            public /* synthetic */ b(IndirectPointerInputChange indirectPointerInputChange, long j11, C2542f3 c2542f3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : indirectPointerInputChange, (i11 & 2) != 0 ? y.a(Long.MAX_VALUE) : j11, (i11 & 4) != 0 ? null : c2542f3, null);
            }
        }

        /* JADX INFO: renamed from: p2.k1$a$c */
        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lp2/k1$a$c;", "Lp2/k1$a;", "Le5/f;", "initialDown", "Lh5/y;", "pointerId", "", "verifyConsumptionInFinalPass", "<init>", "(Le5/f;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Le5/f;", "()Le5/f;", "d", "(Le5/f;)V", "b", "J", "()J", "e", "(J)V", "c", "Z", "()Z", "f", "(Z)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private IndirectPointerInputChange initialDown;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private long pointerId;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private boolean verifyConsumptionInFinalPass;

            public /* synthetic */ c(IndirectPointerInputChange indirectPointerInputChange, long j11, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
                this(indirectPointerInputChange, j11, z11);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final IndirectPointerInputChange getInitialDown() {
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

            public final void d(IndirectPointerInputChange indirectPointerInputChange) {
                this.initialDown = indirectPointerInputChange;
            }

            public final void e(long j11) {
                this.pointerId = j11;
            }

            public final void f(boolean z11) {
                this.verifyConsumptionInFinalPass = z11;
            }

            private c(IndirectPointerInputChange indirectPointerInputChange, long j11, boolean z11) {
                super(null);
                this.initialDown = indirectPointerInputChange;
                this.pointerId = j11;
                this.verifyConsumptionInFinalPass = z11;
            }

            public /* synthetic */ c(IndirectPointerInputChange indirectPointerInputChange, long j11, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : indirectPointerInputChange, (i11 & 2) != 0 ? y.a(Long.MAX_VALUE) : j11, (i11 & 4) != 0 ? false : z11, null);
            }
        }

        /* JADX INFO: renamed from: p2.k1$a$d */
        /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lp2/k1$a$d;", "Lp2/k1$a;", "Lh5/y;", "pointerId", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "b", "(J)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class d extends a {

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

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: p2.k1$b */
    /* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59749a;

        static {
            int[] iArr = new int[a.C0924a.EnumC0925a.values().length];
            try {
                iArr[a.C0924a.EnumC0925a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f59749a = iArr;
        }
    }

    public C2565k1(AbstractC2597s0 abstractC2597s0) {
        this.node = abstractC2597s0;
        e.Companion companion = e.INSTANCE;
        this.previousPositionOnScreen = companion.b();
        this.touchSmooth = new C2574m1();
        this.offsetSmoother = new C2614w1();
        this.nodeOffset = companion.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a.C0924a a() {
        a.C0924a c0924a = this._awaitDownState;
        if (c0924a != null) {
            return c0924a;
        }
        a.C0924a c0924a2 = new a.C0924a(null, false, 3, 0 == true ? 1 : 0);
        this._awaitDownState = c0924a2;
        return c0924a2;
    }

    private final a.b b() {
        a.b bVar = this._awaitGesturePickupState;
        if (bVar != null) {
            return bVar;
        }
        a.b bVar2 = new a.b(null, 0L, null, 7, null);
        this._awaitGesturePickupState = bVar2;
        return bVar2;
    }

    private final a.c c() {
        a.c cVar = this._awaitTouchSlopState;
        if (cVar != null) {
            return cVar;
        }
        a.c cVar2 = new a.c(null, 0L, false, 7, null);
        this._awaitTouchSlopState = cVar2;
        return cVar2;
    }

    private final a.d d() {
        a.d dVar = this._draggingState;
        if (dVar != null) {
            return dVar;
        }
        a.d dVar2 = new a.d(0L, 1, null);
        this._draggingState = dVar2;
        return dVar2;
    }

    private final void e() {
        a.C0924a c0924aA = a();
        c0924aA.c(a.C0924a.EnumC0925a.NotInitialized);
        c0924aA.d(false);
        this.currentDragState = c0924aA;
    }

    private final void f(IndirectPointerInputChange initialDown, long pointerId, C2542f3 touchSlopDetector) {
        a.b bVarB = b();
        bVarB.c(initialDown);
        bVarB.d(pointerId);
        C2542f3.f(touchSlopDetector, 0L, 1, null);
        bVarB.e(touchSlopDetector);
        this.currentDragState = bVarB;
    }

    private final void g(IndirectPointerInputChange initialDown, long pointerId, long initialTouchSlopPositionChange, boolean verifyConsumptionInFinalPass) {
        a.c cVarC = c();
        cVarC.d(initialDown);
        cVarC.e(pointerId);
        C2542f3 c2542f3 = this.touchSlopDetector;
        if (c2542f3 == null) {
            this.touchSlopDetector = new C2542f3(this.node.getOrientationLock(), 0L, 2, null);
        } else {
            if (c2542f3 != null) {
                c2542f3.g(this.node.getOrientationLock());
            }
            C2542f3 c2542f32 = this.touchSlopDetector;
            if (c2542f32 != null) {
                c2542f32.e(initialTouchSlopPositionChange);
            }
        }
        cVarC.f(verifyConsumptionInFinalPass);
        this.currentDragState = cVarC;
    }

    static /* synthetic */ void h(C2565k1 c2565k1, IndirectPointerInputChange indirectPointerInputChange, long j11, long j12, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j12 = e.INSTANCE.c();
        }
        long j13 = j12;
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        c2565k1.g(indirectPointerInputChange, j11, j13, z11);
    }

    private final void i(long pointerId) {
        a.d dVarD = d();
        dVarD.b(pointerId);
        this.currentDragState = dVarD;
    }

    private final void j(c indirectPointerInputEvent, p pass, a.b state) {
        boolean z11;
        if (pass != p.Final) {
            return;
        }
        List<IndirectPointerInputChange> listB = indirectPointerInputEvent.b();
        int size = listB.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                z11 = true;
                break;
            } else {
                if (listB.get(i12).getIsConsumed()) {
                    z11 = false;
                    break;
                }
                i12++;
            }
        }
        List<IndirectPointerInputChange> listB2 = indirectPointerInputEvent.b();
        int size2 = listB2.size();
        while (true) {
            if (i11 >= size2) {
                break;
            }
            if (!listB2.get(i11).getPressed()) {
                i11++;
            } else if (!indirectPointerInputEvent.b().isEmpty()) {
                if (z11) {
                    long jN = C2570l1.n((IndirectPointerInputChange) u.s0(indirectPointerInputEvent.b()), this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()));
                    IndirectPointerInputChange initialDown = state.getInitialDown();
                    s.f(initialDown);
                    long jP = e.p(jN, C2570l1.n(initialDown, this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis())));
                    IndirectPointerInputChange initialDown2 = state.getInitialDown();
                    if (initialDown2 == null) {
                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                    }
                    h(this, initialDown2, state.getPointerId(), jP, false, 8, null);
                    return;
                }
                return;
            }
        }
        e();
    }

    private final void k(c indirectPointerInputEvent, p pass, a.c state) {
        IndirectPointerInputChange indirectPointerInputChange;
        IndirectPointerInputChange indirectPointerInputChange2;
        IndirectPointerInputChange indirectPointerInputChange3;
        if (pass == p.Initial) {
            return;
        }
        List<IndirectPointerInputChange> listB = indirectPointerInputEvent.b();
        int size = listB.size();
        int i11 = 0;
        while (true) {
            indirectPointerInputChange = null;
            if (i11 >= size) {
                indirectPointerInputChange2 = null;
                break;
            }
            indirectPointerInputChange2 = listB.get(i11);
            if (y.b(indirectPointerInputChange2.getId(), state.getPointerId())) {
                break;
            } else {
                i11++;
            }
        }
        IndirectPointerInputChange indirectPointerInputChange4 = indirectPointerInputChange2;
        if (indirectPointerInputChange4 == null) {
            List<IndirectPointerInputChange> listB2 = indirectPointerInputEvent.b();
            int size2 = listB2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size2) {
                    indirectPointerInputChange3 = null;
                    break;
                }
                indirectPointerInputChange3 = listB2.get(i12);
                if (indirectPointerInputChange3.getPressed()) {
                    break;
                } else {
                    i12++;
                }
            }
            indirectPointerInputChange4 = indirectPointerInputChange3;
            if (indirectPointerInputChange4 == null) {
                e();
                return;
            }
            state.e(indirectPointerInputChange4.getId());
        }
        IndirectPointerInputChange indirectPointerInputChange5 = indirectPointerInputChange4;
        if (pass == p.Main) {
            if (indirectPointerInputChange5.getIsConsumed()) {
                IndirectPointerInputChange initialDown = state.getInitialDown();
                if (initialDown == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                }
                long pointerId = state.getPointerId();
                C2542f3 c2542f3 = this.touchSlopDetector;
                if (c2542f3 == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
                f(initialDown, pointerId, c2542f3);
            } else if (C2570l1.j(indirectPointerInputChange5)) {
                List<IndirectPointerInputChange> listB3 = indirectPointerInputEvent.b();
                int size3 = listB3.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        break;
                    }
                    IndirectPointerInputChange indirectPointerInputChange6 = listB3.get(i13);
                    if (indirectPointerInputChange6.getPressed()) {
                        indirectPointerInputChange = indirectPointerInputChange6;
                        break;
                    }
                    i13++;
                }
                IndirectPointerInputChange indirectPointerInputChange7 = indirectPointerInputChange;
                if (indirectPointerInputChange7 == null) {
                    e();
                } else {
                    state.e(indirectPointerInputChange7.getId());
                }
            } else {
                long jA = o().a(C2570l1.n(indirectPointerInputChange5, this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis())), C2570l1.p(indirectPointerInputChange5, this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis())), C2589q0.v((h3) i.a(this.node, c1.u()), m0.INSTANCE.d()));
                if ((9223372034707292159L & jA) != 9205357640488583168L) {
                    indirectPointerInputChange5.a();
                    IndirectPointerInputChange initialDown2 = state.getInitialDown();
                    s.f(initialDown2);
                    t(initialDown2, indirectPointerInputChange5, d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()), jA);
                    s(indirectPointerInputChange5, d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()), jA);
                    i(indirectPointerInputChange5.getId());
                } else {
                    state.f(true);
                }
            }
        }
        if (pass == p.Final && state.getVerifyConsumptionInFinalPass()) {
            if (!indirectPointerInputChange5.getIsConsumed()) {
                state.f(false);
                return;
            }
            IndirectPointerInputChange initialDown3 = state.getInitialDown();
            if (initialDown3 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
            }
            long pointerId2 = state.getPointerId();
            C2542f3 c2542f32 = this.touchSlopDetector;
            if (c2542f32 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
            }
            f(initialDown3, pointerId2, c2542f32);
        }
    }

    private final void l(c indirectPointerInputEvent, p pass, a.d state) {
        IndirectPointerInputChange indirectPointerInputChange;
        IndirectPointerInputChange indirectPointerInputChange2;
        if (pass != p.Main) {
            return;
        }
        long pointerId = state.getPointerId();
        List<IndirectPointerInputChange> listB = indirectPointerInputEvent.b();
        int size = listB.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            indirectPointerInputChange = null;
            if (i12 >= size) {
                indirectPointerInputChange2 = null;
                break;
            }
            indirectPointerInputChange2 = listB.get(i12);
            if (y.b(indirectPointerInputChange2.getId(), pointerId)) {
                break;
            } else {
                i12++;
            }
        }
        IndirectPointerInputChange indirectPointerInputChange3 = indirectPointerInputChange2;
        if (indirectPointerInputChange3 == null) {
            return;
        }
        if (!C2570l1.j(indirectPointerInputChange3)) {
            if (indirectPointerInputChange3.getIsConsumed()) {
                r();
                return;
            } else {
                if (e.k(C2570l1.l(indirectPointerInputChange3, this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()))) == 0.0f) {
                    return;
                }
                s(indirectPointerInputChange3, d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()), C2570l1.k(indirectPointerInputChange3, this.node.getOrientationLock(), d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis())));
                indirectPointerInputChange3.a();
                return;
            }
        }
        List<IndirectPointerInputChange> listB2 = indirectPointerInputEvent.b();
        int size2 = listB2.size();
        while (true) {
            if (i11 >= size2) {
                break;
            }
            IndirectPointerInputChange indirectPointerInputChange4 = listB2.get(i11);
            if (indirectPointerInputChange4.getPressed()) {
                indirectPointerInputChange = indirectPointerInputChange4;
                break;
            }
            i11++;
        }
        IndirectPointerInputChange indirectPointerInputChange5 = indirectPointerInputChange;
        if (indirectPointerInputChange5 != null) {
            state.b(indirectPointerInputChange5.getId());
            return;
        }
        if (indirectPointerInputChange3.getIsConsumed() || !C2570l1.j(indirectPointerInputChange3)) {
            r();
        } else {
            u(indirectPointerInputChange3, d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()));
        }
        e();
    }

    private final void n(c indirectPointerInputEvent, p pass, a.C0924a state) {
        if (!indirectPointerInputEvent.b().isEmpty()) {
            List<IndirectPointerInputChange> listB = indirectPointerInputEvent.b();
            int size = listB.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!C2570l1.i(listB.get(i11))) {
                    return;
                }
            }
            IndirectPointerInputChange indirectPointerInputChange = (IndirectPointerInputChange) u.s0(indirectPointerInputEvent.b());
            a.C0924a.EnumC0925a awaitTouchSlop = b.f59749a[state.getAwaitTouchSlop().ordinal()] == 1 ? !this.node.getStartDragImmediately() ? a.C0924a.EnumC0925a.Yes : a.C0924a.EnumC0925a.No : state.getAwaitTouchSlop();
            state.c(awaitTouchSlop);
            if (pass == p.Initial && awaitTouchSlop == a.C0924a.EnumC0925a.No) {
                indirectPointerInputChange.a();
                state.d(true);
            }
            if (pass == p.Main) {
                if (awaitTouchSlop == a.C0924a.EnumC0925a.Yes) {
                    h(this, indirectPointerInputChange, indirectPointerInputChange.getId(), 0L, false, 12, null);
                } else if (state.getConsumedOnInitial()) {
                    d dVarD = d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis());
                    e.Companion companion = e.INSTANCE;
                    t(indirectPointerInputChange, indirectPointerInputChange, dVarD, companion.c());
                    s(indirectPointerInputChange, d.d(indirectPointerInputEvent.getPrimaryDirectionalMotionAxis()), companion.c());
                    i(indirectPointerInputChange.getId());
                }
            }
        }
    }

    private final C2542f3 o() {
        C2542f3 c2542f3 = this.touchSlopDetector;
        if (c2542f3 != null) {
            return c2542f3;
        }
        throw new IllegalArgumentException("Touch slop detector not initialized.");
    }

    private final g p() {
        g gVar = this.velocityTracker;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    private final void r() {
        this.node.E3(AbstractC2559j0.a.f59690a);
    }

    private final void s(IndirectPointerInputChange change, d primaryDirectionalMotionAxis, long dragAmount) {
        long j11 = C2375b0.j(k.o(this.node));
        if (!e.j(this.previousPositionOnScreen, e.INSTANCE.b()) && !e.j(j11, this.previousPositionOnScreen)) {
            this.nodeOffset = e.q(this.nodeOffset, e.p(j11, this.previousPositionOnScreen));
        }
        this.previousPositionOnScreen = j11;
        EnumC2622y1 orientationLock = this.node.getOrientationLock();
        s.f(orientationLock);
        if (Math.abs(C2535e1.j(dragAmount, orientationLock)) > 2.0f) {
            C2570l1.h(p(), change, this.node.getOrientationLock(), primaryDirectionalMotionAxis, this.touchSmooth, this.nodeOffset);
            this.node.E3(new AbstractC2559j0.b(this.offsetSmoother.b(dragAmount), true, null));
        }
    }

    private final void t(IndirectPointerInputChange down, IndirectPointerInputChange slopTriggerChange, d primaryDirectionalMotionAxis, long overSlopOffset) {
        if (this.velocityTracker == null) {
            this.velocityTracker = new g();
        }
        this.nodeOffset = e.INSTANCE.c();
        C2570l1.h(p(), down, this.node.getOrientationLock(), primaryDirectionalMotionAxis, this.touchSmooth, this.nodeOffset);
        long jP = e.p(C2570l1.n(slopTriggerChange, this.node.getOrientationLock(), primaryDirectionalMotionAxis), overSlopOffset);
        if (this.node.t3().invoke(m0.f(m0.INSTANCE.d())).booleanValue()) {
            this.previousPositionOnScreen = C2375b0.j(k.o(this.node));
            this.node.E3(new AbstractC2559j0.c(jP, null));
        }
        this.offsetSmoother.a();
    }

    private final void u(IndirectPointerInputChange change, d primaryDirectionalMotionAxis) {
        C2570l1.h(p(), change, this.node.getOrientationLock(), primaryDirectionalMotionAxis, this.touchSmooth, this.nodeOffset);
        float f11 = ((h3) i.a(this.node, c1.u())).f();
        long jC = p().c(a0.a(f11, f11));
        p().e();
        this.node.E3(new AbstractC2559j0.d(C2535e1.l(jC), true, null));
    }

    public final void m(c indirectPointerInputEvent, p pass) {
        if (this.currentDragState == null) {
            this.currentDragState = a();
        }
        a aVar = this.currentDragState;
        if (aVar == null) {
            throw new IllegalArgumentException("currentDragState should not be null");
        }
        if (aVar instanceof a.C0924a) {
            n(indirectPointerInputEvent, pass, (a.C0924a) aVar);
            return;
        }
        if (aVar instanceof a.c) {
            k(indirectPointerInputEvent, pass, (a.c) aVar);
        } else if (aVar instanceof a.b) {
            j(indirectPointerInputEvent, pass, (a.b) aVar);
        } else {
            if (!(aVar instanceof a.d)) {
                throw new NoWhenBranchMatchedException();
            }
            l(indirectPointerInputEvent, pass, (a.d) aVar);
        }
    }

    public final void q() {
        e();
        if (this.node.getIsListeningForEvents()) {
            r();
        }
        this.velocityTracker = null;
        this.offsetSmoother.a();
    }
}
