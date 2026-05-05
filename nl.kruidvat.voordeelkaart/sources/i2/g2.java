package i2;

import com.adyen.threeds2.R;
import i2.g2;
import i2.i1;
import java.util.List;
import kotlin.C3791a2;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3835g3;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3962y4;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3841h2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateList;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004MIECB1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010\u0012J'\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\rH\u0007¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b(\u0010'J)\u0010+\u001a\u00020\u00192\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u00102\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\rH\u0000¢\u0006\u0004\b3\u0010\u001eJ\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0014H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0010H\u0000¢\u0006\u0004\b;\u0010\u0012J\u000f\u0010<\u001a\u00020\u0010H\u0000¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00102\u0018\u0010@\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030?R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010>R+\u0010!\u001a\u00028\u00002\u0006\u0010L\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00100R7\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000R8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010U\"\u0004\b\u0001\u0010VR+\u0010[\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010X\u001a\u0004\bY\u0010\u000f\"\u0004\bZ\u0010\u001eR+\u0010^\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010X\u001a\u0004\b\\\u0010\u000f\"\u0004\b]\u0010\u001eR+\u0010c\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010N\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR,\u0010g\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001e\u0010i\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR+\u0010m\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010N\u001a\u0004\bk\u0010`\"\u0004\bl\u0010bR\"\u0010q\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010A\u001a\u0004\bo\u0010\u000f\"\u0004\bp\u0010\u001eR\u001b\u0010t\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010r\u001a\u0004\bs\u0010\u000fR\u0011\u0010v\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bu\u0010PR\u0011\u0010x\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bw\u0010`R$\u0010\"\u001a\u00020\r2\u0006\u0010y\u001a\u00020\r8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010\u000f\"\u0004\b{\u0010\u001eR)\u0010\u007f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000|8F¢\u0006\u0006\u001a\u0004\b}\u0010~R\u001d\u0010\u0082\u0001\u001a\u00020\u00198FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010\u0012\u001a\u0005\b\u0080\u0001\u0010`¨\u0006\u0084\u0001²\u0006\r\u0010\u0083\u0001\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, d2 = {"Li2/g2;", m20.a.f49005b, "", "Li2/s2;", "transitionState", "parentTransition", "", "label", "<init>", "(Li2/s2;Li2/g2;Ljava/lang/String;)V", "(Li2/s2;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "m", "()J", "Ll30/j0;", m20.a.f49006c, "()V", "frameTimeNanos", "", "durationScale", "F", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "G", "(JZ)V", "I", "(J)V", "E", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "targetState", "playTimeNanos", "N", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", "g", "(Li2/g2;)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Li2/g2$d;", "animation", "f", "(Li2/g2$d;)Z", "K", "(Li2/g2$d;)V", "Z", "(Ljava/lang/Object;)V", "h", "(Ljava/lang/Object;Lz3/q;I)V", "O", "Li2/i1$b;", "animationState", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Li2/i1$b;)V", "fraction", "M", "(F)V", "n", "Y", "toString", "()Ljava/lang/String;", "Li2/g2$a;", "deferredAnimation", "J", "(Li2/g2$a;)V", "a", "Li2/s2;", "b", "Li2/g2;", "t", "()Li2/g2;", "c", "Ljava/lang/String;", "r", "<set-?>", "d", "Lz3/i2;", "x", "()Ljava/lang/Object;", "U", "Li2/g2$b;", "e", "v", "()Li2/g2$b;", "(Li2/g2$b;)V", "segment", "Lz3/h2;", "A", "W", "_playTimeNanos", "w", "T", "startTimeNanos", "z", "()Z", "V", "(Z)V", "updateChildrenNeeded", "Ll4/u;", "i", "Ll4/u;", "_animations", "j", "_transitions", "k", "C", "R", "isSeeking", "l", "s", "setLastSeekedTimeNanos$animation_core", "lastSeekedTimeNanos", "Lz3/t5;", "y", "totalDurationNanos", "p", "currentState", "B", "isRunning", "value", "u", "Q", "", "o", "()Ljava/util/List;", "animations", "q", "getHasInitialValueAnimations$annotations", "hasInitialValueAnimations", "runFrameLoop", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g2<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final s2<S> transitionState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g2<?> parentTransition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 targetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 segment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3841h2 _playTimeNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3841h2 startTimeNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 updateChildrenNeeded;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<g2<S>.d<?, ?>> _animations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<g2<?>> _transitions;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isSeeking;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastSeekedTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 totalDurationNanos;

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0011B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJG\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u001e\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR{\u0010$\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u001dR\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\u001e2.\u0010\u001f\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u001dR\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\u001e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"\"\u0004\b \u0010#¨\u0006%"}, d2 = {"Li2/g2$a;", "T", "Li2/s;", "V", "", "Li2/u2;", "typeConverter", "", "label", "<init>", "(Li2/g2;Li2/u2;Ljava/lang/String;)V", "Lkotlin/Function1;", "Li2/g2$b;", "Li2/h0;", "transitionSpec", "targetValueByState", "Lz3/t5;", "a", "(Lz30/l;Lz30/l;)Lz3/t5;", "Ll30/j0;", "d", "()V", "Li2/u2;", "getTypeConverter", "()Li2/u2;", "b", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Li2/g2$a$a;", "Li2/g2;", "<set-?>", "c", "Lz3/i2;", "()Li2/g2$a$a;", "(Li2/g2$a$a;)V", "data", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a<T, V extends s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 data = C3886n5.e(null, null, 2, null);

        /* JADX INFO: renamed from: i2.g2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004BY\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0011\u0010\u0012R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R:\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Li2/g2$a$a;", "T", "Li2/s;", "V", "Lz3/t5;", "Li2/g2$d;", "Li2/g2;", "animation", "Lkotlin/Function1;", "Li2/g2$b;", "Li2/h0;", "transitionSpec", "targetValueByState", "<init>", "(Li2/g2$a;Li2/g2$d;Lz30/l;Lz30/l;)V", "segment", "Ll30/j0;", "l", "(Li2/g2$b;)V", "a", "Li2/g2$d;", "b", "()Li2/g2$d;", "Lz30/l;", "d", "()Lz30/l;", "j", "(Lz30/l;)V", "c", "h", "getValue", "()Ljava/lang/Object;", "value", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public final class C0505a<T, V extends s> implements InterfaceC3928t5<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final g2<S>.d<T, V> animation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private z30.l<? super b<S>, ? extends h0<T>> transitionSpec;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private z30.l<? super S, ? extends T> targetValueByState;

            public C0505a(g2<S>.d<T, V> dVar, z30.l<? super b<S>, ? extends h0<T>> lVar, z30.l<? super S, ? extends T> lVar2) {
                this.animation = dVar;
                this.transitionSpec = lVar;
                this.targetValueByState = lVar2;
            }

            public final g2<S>.d<T, V> b() {
                return this.animation;
            }

            public final z30.l<S, T> c() {
                return this.targetValueByState;
            }

            public final z30.l<b<S>, h0<T>> d() {
                return this.transitionSpec;
            }

            @Override // kotlin.InterfaceC3928t5
            public T getValue() {
                l(g2.this.v());
                return this.animation.getValue();
            }

            public final void h(z30.l<? super S, ? extends T> lVar) {
                this.targetValueByState = lVar;
            }

            public final void j(z30.l<? super b<S>, ? extends h0<T>> lVar) {
                this.transitionSpec = lVar;
            }

            public final void l(b<S> segment) {
                T tInvoke = this.targetValueByState.invoke(segment.c());
                if (!g2.this.C()) {
                    this.animation.P(tInvoke, this.transitionSpec.invoke(segment));
                } else {
                    this.animation.N(this.targetValueByState.invoke(segment.e()), tInvoke, this.transitionSpec.invoke(segment));
                }
            }
        }

        public a(u2<T, V> u2Var, String str) {
            this.typeConverter = u2Var;
            this.label = str;
        }

        public final InterfaceC3928t5<T> a(z30.l<? super b<S>, ? extends h0<T>> transitionSpec, z30.l<? super S, ? extends T> targetValueByState) {
            g2<S>.C0505a<T, V>.a<T, V> c0505aB = b();
            if (c0505aB == null) {
                g2<S> g2Var = g2.this;
                c0505aB = new C0505a<>(g2Var.new d(targetValueByState.invoke(g2Var.p()), n.i(this.typeConverter, targetValueByState.invoke(g2.this.p())), this.typeConverter, this.label), transitionSpec, targetValueByState);
                g2<S> g2Var2 = g2.this;
                c(c0505aB);
                g2Var2.f(c0505aB.b());
            }
            g2<S> g2Var3 = g2.this;
            c0505aB.h(targetValueByState);
            c0505aB.j(transitionSpec);
            c0505aB.l(g2Var3.v());
            return c0505aB;
        }

        public final g2<S>.C0505a<T, V>.a<T, V> b() {
            return (C0505a) this.data.getValue();
        }

        public final void c(g2<S>.C0505a<T, V>.a<T, V> c0505a) {
            this.data.setValue(c0505a);
        }

        public final void d() {
            g2<S>.C0505a<T, V>.a<T, V> c0505aB = b();
            if (c0505aB != null) {
                g2<S> g2Var = g2.this;
                c0505aB.b().N(c0505aB.c().invoke(g2Var.v().e()), c0505aB.c().invoke(g2Var.v().c()), c0505aB.d().invoke(g2Var.v()));
            }
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Li2/g2$b;", m20.a.f49005b, "", "targetState", "", "g", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", "initialState", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b<S> {
        S c();

        S e();

        default boolean g(S s11, S s12) {
            return kotlin.jvm.internal.s.e(s11, e()) && kotlin.jvm.internal.s.e(s12, c());
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Li2/g2$c;", m20.a.f49005b, "Li2/g2$b;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "b", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final S initialState;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final S targetState;

        public c(S s11, S s12) {
            this.initialState = s11;
            this.targetState = s12;
        }

        @Override // i2.g2.b
        public S c() {
            return this.targetState;
        }

        @Override // i2.g2.b
        public S e() {
            return this.initialState;
        }

        public boolean equals(Object other) {
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return kotlin.jvm.internal.s.e(e(), bVar.e()) && kotlin.jvm.internal.s.e(c(), bVar.c());
        }

        public int hashCode() {
            S sE = e();
            int iHashCode = (sE != null ? sE.hashCode() : 0) * 31;
            S sC = c();
            return iHashCode + (sC != null ? sC.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b)\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b,\u0010-R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b3\u0010&R+\u0010'\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R7\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b<\u0010@\"\u0004\bA\u0010BRC\u0010H\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020C2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020C8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u00106\u001a\u0004\b5\u0010E\"\u0004\bF\u0010GR$\u0010N\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010#R$\u0010Q\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR+\u0010W\u001a\u00020\r2\u0006\u00104\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00106\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR+\u0010\\\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\u001fR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R+\u0010b\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bY\u00106\u001a\u0004\b`\u00108\"\u0004\ba\u0010:R\u0016\u0010d\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010cR+\u0010h\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010e\u001a\u0004\bO\u0010f\"\u0004\bg\u0010\u0018R\u0016\u0010i\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010^R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010j¨\u0006l"}, d2 = {"Li2/g2$d;", "T", "Li2/s;", "V", "Lz3/t5;", "initialValue", "initialVelocityVector", "Li2/u2;", "typeConverter", "", "label", "<init>", "(Li2/g2;Ljava/lang/Object;Li2/s;Li2/u2;Ljava/lang/String;)V", "", "isInterrupted", "Ll30/j0;", "G", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "o", "(JZ)V", "r", "(J)V", "O", "()V", "p", "", "fraction", "q", "(F)V", "Li2/i1$b;", "animationState", "z", "(Li2/i1$b;)V", "b", "toString", "()Ljava/lang/String;", "targetValue", "Li2/h0;", "animationSpec", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/Object;Li2/h0;)V", "N", "(Ljava/lang/Object;Ljava/lang/Object;Li2/h0;)V", "a", "Li2/u2;", "getTypeConverter", "()Li2/u2;", "Ljava/lang/String;", "getLabel", "<set-?>", "c", "Lz3/i2;", "m", "()Ljava/lang/Object;", "C", "(Ljava/lang/Object;)V", "Li2/m1;", "d", "Li2/m1;", "defaultSpring", "e", "()Li2/h0;", "v", "(Li2/h0;)V", "Li2/b2;", "f", "()Li2/b2;", "t", "(Li2/b2;)V", "animation", "g", "Li2/i1$b;", "j", "()Li2/i1$b;", "setInitialValueState$animation_core", "initialValueState", "h", "Li2/b2;", "initialValueAnimation", "i", "n", "()Z", "x", "(Z)V", "isFinished", "Lz3/f2;", "l", "()F", "B", "resetSnapValue", "k", "Z", "useOnlyInitialValue", "getValue", "F", "value", "Li2/s;", "velocityVector", "Lz3/h2;", "()J", "w", "durationNanos", "isSeeking", "Li2/h0;", "interruptionSpec", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class d<T, V extends s> implements InterfaceC3928t5<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 targetValue;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final m1<T> defaultSpring;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 animationSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 animation;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private i1.b initialValueState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private b2<T, V> initialValueAnimation;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 isFinished;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3827f2 resetSnapValue;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private boolean useOnlyInitialValue;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 value;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private V velocityVector;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3841h2 durationNanos;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private boolean isSeeking;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final h0<T> interruptionSpec;

        public d(T t11, V v11, u2<T, V> u2Var, String str) {
            T tInvoke;
            this.typeConverter = u2Var;
            this.label = str;
            this.targetValue = C3886n5.e(t11, null, 2, null);
            m1<T> m1VarJ = l.j(0.0f, 0.0f, null, 7, null);
            this.defaultSpring = m1VarJ;
            this.animationSpec = C3886n5.e(m1VarJ, null, 2, null);
            this.animation = C3886n5.e(new b2(d(), u2Var, t11, m(), v11), null, 2, null);
            this.isFinished = C3886n5.e(Boolean.TRUE, null, 2, null);
            this.resetSnapValue = C3835g3.a(-1.0f);
            this.value = C3886n5.e(t11, null, 2, null);
            this.velocityVector = v11;
            this.durationNanos = C3962y4.a(c().getDurationNanos());
            Float f11 = c4.h().get(u2Var);
            if (f11 != null) {
                float fFloatValue = f11.floatValue();
                V vInvoke = u2Var.a().invoke(t11);
                int size = vInvoke.getSize();
                for (int i11 = 0; i11 < size; i11++) {
                    vInvoke.e(i11, fFloatValue);
                }
                tInvoke = this.typeConverter.b().invoke(vInvoke);
            } else {
                tInvoke = null;
            }
            this.interruptionSpec = l.j(0.0f, 0.0f, tInvoke, 3, null);
        }

        private final void C(T t11) {
            this.targetValue.setValue(t11);
        }

        private final void G(T initialValue, boolean isInterrupted) {
            b2<T, V> b2Var = this.initialValueAnimation;
            if (kotlin.jvm.internal.s.e(b2Var != null ? b2Var.g() : null, m())) {
                t(new b2<>(this.interruptionSpec, this.typeConverter, initialValue, initialValue, t.g(this.velocityVector)));
                this.useOnlyInitialValue = true;
                w(c().getDurationNanos());
                return;
            }
            k kVarD = (!isInterrupted || this.isSeeking || (d() instanceof m1)) ? d() : this.interruptionSpec;
            if (g2.this.u() > 0) {
                kVarD = l.c(kVarD, g2.this.u());
            }
            t(new b2<>(kVarD, this.typeConverter, initialValue, m(), this.velocityVector));
            w(c().getDurationNanos());
            this.useOnlyInitialValue = false;
            g2.this.D();
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void M(d dVar, Object obj, boolean z11, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = dVar.getValue();
            }
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            dVar.G(obj, z11);
        }

        private final T m() {
            return this.targetValue.getValue();
        }

        private final void t(b2<T, V> b2Var) {
            this.animation.setValue(b2Var);
        }

        private final void v(h0<T> h0Var) {
            this.animationSpec.setValue(h0Var);
        }

        public final void B(float f11) {
            this.resetSnapValue.J(f11);
        }

        public void F(T t11) {
            this.value.setValue(t11);
        }

        public final void N(T initialValue, T targetValue, h0<T> animationSpec) {
            C(targetValue);
            v(animationSpec);
            if (kotlin.jvm.internal.s.e(c().i(), initialValue) && kotlin.jvm.internal.s.e(c().g(), targetValue)) {
                return;
            }
            M(this, initialValue, false, 2, null);
        }

        public final void O() {
            b2<T, V> b2Var;
            i1.b bVar = this.initialValueState;
            if (bVar == null || (b2Var = this.initialValueAnimation) == null) {
                return;
            }
            long jF = b40.a.f(bVar.getDurationNanos() * ((double) bVar.getValue()));
            T tF = b2Var.f(jF);
            if (this.useOnlyInitialValue) {
                c().k(tF);
            }
            c().j(tF);
            w(c().getDurationNanos());
            if (l() == -2.0f || this.useOnlyInitialValue) {
                F(tF);
            } else {
                r(g2.this.u());
            }
            if (jF < bVar.getDurationNanos()) {
                bVar.k(false);
            } else {
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
        }

        public final void P(T targetValue, h0<T> animationSpec) {
            if (this.useOnlyInitialValue) {
                b2<T, V> b2Var = this.initialValueAnimation;
                if (kotlin.jvm.internal.s.e(targetValue, b2Var != null ? b2Var.g() : null)) {
                    return;
                }
            }
            if (kotlin.jvm.internal.s.e(m(), targetValue) && l() == -1.0f) {
                return;
            }
            C(targetValue);
            v(animationSpec);
            G(l() == -3.0f ? targetValue : getValue(), !n());
            x(l() == -3.0f);
            if (l() >= 0.0f) {
                F(c().f((long) (c().getDurationNanos() * l())));
            } else if (l() == -3.0f) {
                F(targetValue);
            }
            this.useOnlyInitialValue = false;
            B(-1.0f);
        }

        public final void b() {
            this.initialValueAnimation = null;
            this.initialValueState = null;
            this.useOnlyInitialValue = false;
        }

        public final b2<T, V> c() {
            return (b2) this.animation.getValue();
        }

        public final h0<T> d() {
            return (h0) this.animationSpec.getValue();
        }

        @Override // kotlin.InterfaceC3928t5
        public T getValue() {
            return this.value.getValue();
        }

        public final long h() {
            return this.durationNanos.e();
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final i1.b getInitialValueState() {
            return this.initialValueState;
        }

        public final float l() {
            return this.resetSnapValue.a();
        }

        public final boolean n() {
            return ((Boolean) this.isFinished.getValue()).booleanValue();
        }

        public final void o(long playTimeNanos, boolean scaleToEnd) {
            if (scaleToEnd) {
                playTimeNanos = c().getDurationNanos();
            }
            F(c().f(playTimeNanos));
            this.velocityVector = (V) c().b(playTimeNanos);
            if (c().c(playTimeNanos)) {
                x(true);
            }
        }

        public final void p() {
            B(-2.0f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void q(float fraction) {
            if (fraction != -4.0f && fraction != -5.0f) {
                B(fraction);
                return;
            }
            b2<T, V> b2Var = this.initialValueAnimation;
            if (b2Var != null) {
                c().j(b2Var.g());
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
            Object objI = fraction == -4.0f ? c().i() : c().g();
            c().j(objI);
            c().k(objI);
            F(objI);
            w(c().getDurationNanos());
        }

        public final void r(long playTimeNanos) {
            if (l() == -1.0f) {
                this.isSeeking = true;
                if (kotlin.jvm.internal.s.e(c().g(), c().i())) {
                    F(c().g());
                } else {
                    F(c().f(playTimeNanos));
                    this.velocityVector = (V) c().b(playTimeNanos);
                }
            }
        }

        public String toString() {
            return "current value: " + getValue() + ", target: " + m() + ", spec: " + d();
        }

        public final void w(long j11) {
            this.durationNanos.Y(j11);
        }

        public final void x(boolean z11) {
            this.isFinished.setValue(Boolean.valueOf(z11));
        }

        public final void z(i1.b animationState) {
            if (!kotlin.jvm.internal.s.e(c().g(), c().i())) {
                this.initialValueAnimation = c();
                this.initialValueState = animationState;
            }
            t(new b2<>(this.interruptionSpec, this.typeConverter, getValue(), getValue(), t.g(this.velocityVector)));
            w(c().getDurationNanos());
            this.useOnlyInitialValue = true;
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", f = "Transition.kt", l = {1202}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f36156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f36158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g2<S> f36159d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g2<S> g2Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f36159d = g2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 l(g2 g2Var, float f11, long j11) {
            if (!g2Var.C()) {
                g2Var.F(j11, f11);
            }
            return l30.j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f36159d, continuation);
            eVar.f36158c = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            final float fE;
            f70.o0 o0Var;
            Object objF = q30.b.f();
            int i11 = this.f36157b;
            if (i11 == 0) {
                l30.v.b(obj);
                f70.o0 o0Var2 = (f70.o0) this.f36158c;
                fE = a2.E(o0Var2.getCoroutineContext());
                o0Var = o0Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fE = this.f36156a;
                o0Var = (f70.o0) this.f36158c;
                l30.v.b(obj);
            }
            while (f70.p0.h(o0Var)) {
                final g2<S> g2Var = this.f36159d;
                z30.l lVar = new z30.l() { // from class: i2.h2
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return g2.e.l(g2Var, fE, ((Long) obj2).longValue());
                    }
                };
                this.f36158c = o0Var;
                this.f36156a = fE;
                this.f36157b = 1;
                if (C3791a2.c(lVar, this) == objF) {
                    return objF;
                }
            }
            return l30.j0.f45804a;
        }
    }

    public g2(s2<S> s2Var, g2<?> g2Var, String str) {
        this.transitionState = s2Var;
        this.parentTransition = g2Var;
        this.label = str;
        this.targetState = C3886n5.e(p(), null, 2, null);
        this.segment = C3886n5.e(new c(p(), p()), null, 2, null);
        this._playTimeNanos = C3962y4.a(0L);
        this.startTimeNanos = C3962y4.a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded = C3886n5.e(bool, null, 2, null);
        this._animations = C3837g5.f();
        this._transitions = C3837g5.f();
        this.isSeeking = C3886n5.e(bool, null, 2, null);
        this.totalDurationNanos = C3837g5.e(new z30.a() { // from class: i2.f2
            @Override // z30.a
            public final Object invoke() {
                return Long.valueOf(g2.X(this.f36110a));
            }
        });
        s2Var.f(this);
    }

    private final long A() {
        return this._playTimeNanos.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        V(true);
        if (C()) {
            SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
            int size = uVar.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                g2<S>.d<?, ?> dVar = uVar.get(i11);
                jMax = Math.max(jMax, dVar.h());
                dVar.r(this.lastSeekedTimeNanos);
            }
            V(false);
        }
    }

    private final void S(b<S> bVar) {
        this.segment.setValue(bVar);
    }

    private final void V(boolean z11) {
        this.updateChildrenNeeded.setValue(Boolean.valueOf(z11));
    }

    private final void W(long j11) {
        this._playTimeNanos.Y(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long X(g2 g2Var) {
        return g2Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(g2 g2Var) {
        return !kotlin.jvm.internal.s.e(g2Var.x(), g2Var.p()) || g2Var.B() || g2Var.z();
    }

    private static final boolean j(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 k(f70.o0 o0Var, g2 g2Var, C3812d1 c3812d1) {
        f70.k.d(o0Var, null, f70.q0.UNDISPATCHED, new e(g2Var, null), 1, null);
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(g2 g2Var, Object obj, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        g2Var.h(obj, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private final long m() {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, uVar.get(i11).h());
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            jMax = Math.max(jMax, uVar2.get(i12).m());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean z() {
        return ((Boolean) this.updateChildrenNeeded.getValue()).booleanValue();
    }

    public final boolean B() {
        return w() != Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C() {
        return ((Boolean) this.isSeeking.getValue()).booleanValue();
    }

    public final void E() {
        H();
        this.transitionState.g();
    }

    public final void F(long frameTimeNanos, float durationScale) {
        if (w() == Long.MIN_VALUE) {
            I(frameTimeNanos);
        }
        long jW = frameTimeNanos - w();
        if (durationScale != 0.0f) {
            jW = b40.a.f(jW / ((double) durationScale));
        }
        Q(jW);
        G(jW, durationScale == 0.0f);
    }

    public final void G(long scaledPlayTimeNanos, boolean scaleToEnd) {
        boolean z11 = true;
        if (w() == Long.MIN_VALUE) {
            I(scaledPlayTimeNanos);
        } else if (!this.transitionState.c()) {
            this.transitionState.e(true);
        }
        V(false);
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            g2<S>.d<?, ?> dVar = uVar.get(i11);
            if (!dVar.n()) {
                dVar.o(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!dVar.n()) {
                z11 = false;
            }
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            g2<?> g2Var = uVar2.get(i12);
            if (!kotlin.jvm.internal.s.e(g2Var.x(), g2Var.p())) {
                g2Var.G(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!kotlin.jvm.internal.s.e(g2Var.x(), g2Var.p())) {
                z11 = false;
            }
        }
        if (z11) {
            H();
        }
    }

    public final void H() {
        T(Long.MIN_VALUE);
        s2<S> s2Var = this.transitionState;
        if (s2Var instanceof a1) {
            ((a1) s2Var).d(x());
        }
        Q(0L);
        this.transitionState.e(false);
        SnapshotStateList<g2<?>> uVar = this._transitions;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).H();
        }
    }

    public final void I(long frameTimeNanos) {
        T(frameTimeNanos);
        this.transitionState.e(true);
    }

    public final void J(g2<S>.a<?, ?> deferredAnimation) {
        g2<S>.d<?, ?> dVarB;
        g2<S>.C0505a<?, ?>.a<?, V> c0505aB = deferredAnimation.b();
        if (c0505aB == 0 || (dVarB = c0505aB.b()) == null) {
            return;
        }
        K(dVarB);
    }

    public final void K(g2<S>.d<?, ?> animation) {
        this._animations.remove(animation);
    }

    public final boolean L(g2<?> transition) {
        return this._transitions.remove(transition);
    }

    public final void M(float fraction) {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).q(fraction);
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            uVar2.get(i12).M(fraction);
        }
    }

    public final void N(S initialState, S targetState, long playTimeNanos) {
        T(Long.MIN_VALUE);
        this.transitionState.e(false);
        if (!C() || !kotlin.jvm.internal.s.e(p(), initialState) || !kotlin.jvm.internal.s.e(x(), targetState)) {
            if (!kotlin.jvm.internal.s.e(p(), initialState)) {
                s2<S> s2Var = this.transitionState;
                if (s2Var instanceof a1) {
                    ((a1) s2Var).d(initialState);
                }
            }
            U(targetState);
            R(true);
            S(new c(initialState, targetState));
        }
        SnapshotStateList<g2<?>> uVar = this._transitions;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            g2<?> g2Var = uVar.get(i11);
            kotlin.jvm.internal.s.g(g2Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (g2Var.C()) {
                g2Var.N(g2Var.p(), g2Var.x(), playTimeNanos);
            }
        }
        SnapshotStateList<g2<S>.d<?, ?>> uVar2 = this._animations;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            uVar2.get(i12).r(playTimeNanos);
        }
        this.lastSeekedTimeNanos = playTimeNanos;
    }

    public final void O(long playTimeNanos) {
        if (w() == Long.MIN_VALUE) {
            T(playTimeNanos);
        }
        Q(playTimeNanos);
        V(false);
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).r(playTimeNanos);
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            g2<?> g2Var = uVar2.get(i12);
            if (!kotlin.jvm.internal.s.e(g2Var.x(), g2Var.p())) {
                g2Var.O(playTimeNanos);
            }
        }
    }

    public final void P(i1.b animationState) {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).z(animationState);
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            uVar2.get(i12).P(animationState);
        }
    }

    public final void Q(long j11) {
        if (this.parentTransition == null) {
            W(j11);
        }
    }

    public final void R(boolean z11) {
        this.isSeeking.setValue(Boolean.valueOf(z11));
    }

    public final void T(long j11) {
        this.startTimeNanos.Y(j11);
    }

    public final void U(S s11) {
        this.targetState.setValue(s11);
    }

    public final void Y() {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).O();
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            uVar2.get(i12).Y();
        }
    }

    public final void Z(S targetState) {
        if (kotlin.jvm.internal.s.e(x(), targetState)) {
            return;
        }
        S(new c(x(), targetState));
        if (!kotlin.jvm.internal.s.e(p(), x())) {
            this.transitionState.d(x());
        }
        U(targetState);
        if (!B()) {
            V(true);
        }
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).p();
        }
    }

    public final boolean f(g2<S>.d<?, ?> animation) {
        return this._animations.add(animation);
    }

    public final boolean g(g2<?> transition) {
        return this._transitions.add(transition);
    }

    public final void h(final S s11, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1493585151);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(s11) : interfaceC3901qJ.G(s11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(this) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1493585151, i12, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1180)");
            }
            if (C()) {
                interfaceC3901qJ.Y(416369985);
            } else {
                interfaceC3901qJ.Y(466062241);
                Z(s11);
                int i13 = i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                boolean z11 = i13 == 32;
                Object objE = interfaceC3901qJ.E();
                if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = C3837g5.e(new z30.a() { // from class: i2.c2
                        @Override // z30.a
                        public final Object invoke() {
                            return Boolean.valueOf(g2.i(this.f36079a));
                        }
                    });
                    interfaceC3901qJ.w(objE);
                }
                if (j((InterfaceC3928t5) objE)) {
                    interfaceC3901qJ.Y(466470356);
                    Object objE2 = interfaceC3901qJ.E();
                    InterfaceC3901q.Companion aVar = InterfaceC3901q.INSTANCE;
                    if (objE2 == aVar.a()) {
                        objE2 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                        interfaceC3901qJ.w(objE2);
                    }
                    final f70.o0 o0Var = (f70.o0) objE2;
                    boolean zG = interfaceC3901qJ.G(o0Var) | (i13 == 32);
                    Object objE3 = interfaceC3901qJ.E();
                    if (zG || objE3 == aVar.a()) {
                        objE3 = new z30.l() { // from class: i2.d2
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return g2.k(o0Var, this, (C3812d1) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE3);
                    }
                    C3833g1.b(o0Var, this, (z30.l) objE3, interfaceC3901qJ, i13);
                } else {
                    interfaceC3901qJ.Y(416369985);
                }
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: i2.e2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g2.l(this.f36106a, s11, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void n() {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            uVar.get(i11).b();
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            uVar2.get(i12).n();
        }
    }

    public final List<g2<S>.d<?, ?>> o() {
        return this._animations;
    }

    public final S p() {
        return this.transitionState.a();
    }

    public final boolean q() {
        SnapshotStateList<g2<S>.d<?, ?>> uVar = this._animations;
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (uVar.get(i11).getInitialValueState() != null) {
                return true;
            }
        }
        SnapshotStateList<g2<?>> uVar2 = this._transitions;
        int size2 = uVar2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (uVar2.get(i12).q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getLastSeekedTimeNanos() {
        return this.lastSeekedTimeNanos;
    }

    public final g2<?> t() {
        return this.parentTransition;
    }

    public String toString() {
        List<g2<S>.d<?, ?>> listO = o();
        int size = listO.size();
        String str = "Transition animation values: ";
        for (int i11 = 0; i11 < size; i11++) {
            str = str + listO.get(i11) + ", ";
        }
        return str;
    }

    public final long u() {
        g2<?> g2Var = this.parentTransition;
        return g2Var != null ? g2Var.u() : A();
    }

    public final b<S> v() {
        return (b) this.segment.getValue();
    }

    public final long w() {
        return this.startTimeNanos.e();
    }

    public final S x() {
        return (S) this.targetState.getValue();
    }

    public final long y() {
        return ((Number) this.totalDurationNanos.getValue()).longValue();
    }

    public g2(s2<S> s2Var, String str) {
        this(s2Var, null, str);
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"i2/g2$f", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f implements InterfaceC3805c1 {
        @Override // kotlin.InterfaceC3805c1
        public void d() {
        }
    }

    public g2(S s11, String str) {
        this(new a1(s11), null, str);
    }
}
