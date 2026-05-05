package kotlin;

import android.os.Trace;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C2409j2;
import kotlin.C3660k1;
import kotlin.C3701u2;
import kotlin.InterfaceC3885n4;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.c;
import n2.q0;
import n5.h2;
import n5.i2;
import s2.e;
import y60.b;
import y60.w;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: x2.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJC\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\n*\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010'R(\u0010.\u001a\u00020\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010'\u0012\u0004\b-\u0010\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lx2/u2;", "", "Lx2/j0;", "itemContentFactory", "Ll5/j2;", "subcomposeLayoutState", "Lx2/y2;", "executor", "<init>", "(Lx2/j0;Ll5/j2;Lx2/y2;)V", "Ll30/j0;", "g", "()V", "", "index", "Ll6/c;", "constraints", "Lx2/v2;", "prefetchMetrics", "", "isHighPriority", "Lkotlin/Function1;", "Lx2/k1$c;", "onItemPremeasured", "Lx2/k1$b;", "h", "(IJLx2/v2;ZLz30/l;)Lx2/k1$b;", "Lx2/w2;", "request", "e", "(Lx2/y2;Lx2/w2;Z)V", "d", "(ILx2/v2;)Lx2/w2;", "a", "Lx2/j0;", "b", "Ll5/j2;", "c", "Lx2/y2;", "Z", "isStateActive", "f", "()Z", "setShouldPauseBetweenPrecompositionAndPremeasure$foundation", "(Z)V", "getShouldPauseBetweenPrecompositionAndPremeasure$foundation$annotations", "shouldPauseBetweenPrecompositionAndPremeasure", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3701u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3655j0 itemContentFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2409j2 subcomposeLayoutState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3717y2 executor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isStateActive = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean shouldPauseBetweenPrecompositionAndPremeasure;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2.u2$a */
    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBA\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u0015*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u000b*\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\u001cJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u001aJ\u0019\u0010.\u001a\f\u0018\u00010,R\u00060\u0000R\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u001cJ\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u001cJ\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u00020\u0015*\u00020\u001eH\u0016¢\u0006\u0004\b6\u0010 J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010=R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010LR\u0016\u0010N\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010LR\u0016\u0010P\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u0018\u0010R\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010QR\u0016\u0010S\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010LR \u0010U\u001a\f\u0018\u00010,R\u00060\u0000R\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010TR\u0016\u0010V\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010LR\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010XR\u0016\u0010]\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010LR\u0014\u0010_\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010^R\u0014\u0010`\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010<¨\u0006a"}, d2 = {"Lx2/u2$a;", "Lx2/k1$b;", "Lx2/w2;", "Lx2/k1$c;", "", "index", "Lx2/v2;", "prefetchMetrics", "Lx2/a3;", "priorityPrefetchScheduler", "Lkotlin/Function1;", "Ll30/j0;", "onItemPremeasured", "<init>", "(Lx2/u2;ILx2/v2;Lx2/a3;Lz30/l;)V", "Ll6/c;", "constraints", "(Lx2/u2;IJLx2/v2;Lx2/a3;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "available", "average", "", "s", "(JJ)Z", "availableTimeNanos", "p", "(J)V", "t", "()V", "h", "Lx2/x2;", "i", "(Lx2/x2;)Z", "", "key", "contentType", "Lx2/c;", "averages", "n", "(Lx2/x2;Ljava/lang/Object;Ljava/lang/Object;Lx2/c;)V", "l", "(Ljava/lang/Object;Ljava/lang/Object;)V", "k", "m", "Lx2/u2$a$a;", "Lx2/u2;", "q", "()Lx2/u2$a$a;", "cancel", "a", "placeableIndex", "Ll6/s;", "e", "(I)J", "b", "", "toString", "()Ljava/lang/String;", "I", "getIndex", "()I", "Lx2/v2;", "c", "Lx2/a3;", "d", "Lz30/l;", "Ll6/c;", "premeasureConstraints", "Ll5/j2$b;", "f", "Ll5/j2$b;", "precomposeHandle", "Ll5/j2$a;", "g", "Ll5/j2$a;", "pausedPrecomposition", "Z", "isMeasured", "isCanceled", "j", "isApplied", "Ljava/lang/Object;", "keyUsedForComposition", "hasResolvedNestedPrefetches", "Lx2/u2$a$a;", "nestedPrefetchController", "isUrgent", "o", "J", "elapsedTimeNanos", "Ly60/w$a$a;", "startTime", "r", "pauseRequested", "()Z", "isComposed", "placeablesCount", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    final class a implements C3660k1.b, InterfaceC3709w2, C3660k1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final C3705v2 prefetchMetrics;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3616a3 priorityPrefetchScheduler;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final l<C3660k1.c, j0> onItemPremeasured;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private c premeasureConstraints;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private C2409j2.b precomposeHandle;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private C2409j2.a pausedPrecomposition;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean isMeasured;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean isCanceled;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean isApplied;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private Object keyUsedForComposition;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private boolean hasResolvedNestedPrefetches;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private C1267a nestedPrefetchController;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private boolean isUrgent;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private long availableTimeNanos;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private long elapsedTimeNanos;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private long startTime;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private boolean pauseRequested;

        /* JADX INFO: renamed from: x2.u2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c\"\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Lx2/u2$a$a;", "", "", "Lx2/k1;", "states", "<init>", "(Lx2/u2$a;Ljava/util/List;)V", "Lx2/x2;", "", "nestedPrefetchCount", "", "isUrgent", "c", "(Lx2/x2;IZ)Z", "a", "()I", "b", "Ljava/util/List;", "", "Lx2/w2;", "[Ljava/util/List;", "requestsByState", "I", "stateIndex", "d", "requestIndex", "e", "Z", "()Z", "(Z)V", "executedNestedPrefetch", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        private final class C1267a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final List<C3660k1> states;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final List<InterfaceC3709w2>[] requestsByState;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private int stateIndex;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private int requestIndex;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private boolean executedNestedPrefetch;

            public C1267a(List<C3660k1> list) {
                this.states = list;
                this.requestsByState = new List[list.size()];
                if (list.isEmpty()) {
                    e.a("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final int a() {
                List<C3660k1> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i11 = 0; i11 < size; i11++) {
                    iMin = Math.min(iMin, list.get(i11).getIdealNestedPrefetchCount());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final int b() {
                List<C3660k1> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i11 = 0; i11 < size; i11++) {
                    iMin = Math.min(iMin, list.get(i11).getLastNumberOfNestedPrefetchItems());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            /* JADX WARN: Finally extract failed */
            public final boolean c(InterfaceC3713x2 interfaceC3713x2, int i11, boolean z11) {
                if (this.stateIndex >= this.states.size()) {
                    return false;
                }
                if (a.this.isCanceled) {
                    e.c("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                try {
                    List<C3660k1> list = this.states;
                    int size = list.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        list.get(i12).l(i11);
                    }
                    j0 j0Var = j0.f45804a;
                    Trace.endSection();
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (this.stateIndex < this.states.size()) {
                        try {
                            if (this.requestsByState[this.stateIndex] == null) {
                                if (interfaceC3713x2.a() <= 0) {
                                    Trace.endSection();
                                    return true;
                                }
                                List<InterfaceC3709w2>[] listArr = this.requestsByState;
                                int i13 = this.stateIndex;
                                listArr[i13] = this.states.get(i13).b();
                            }
                            List<InterfaceC3709w2> list2 = this.requestsByState[this.stateIndex];
                            s.f(list2);
                            while (this.requestIndex < list2.size()) {
                                InterfaceC3709w2 interfaceC3709w2 = list2.get(this.requestIndex);
                                if (z11) {
                                    a aVar = interfaceC3709w2 instanceof a ? (a) interfaceC3709w2 : null;
                                    if (aVar != null) {
                                        aVar.a();
                                    }
                                }
                                this.executedNestedPrefetch = true;
                                if (interfaceC3709w2.b(interfaceC3713x2)) {
                                    Trace.endSection();
                                    return true;
                                }
                                this.requestIndex++;
                            }
                            this.requestIndex = 0;
                            this.stateIndex++;
                        } finally {
                            Trace.endSection();
                        }
                    }
                    j0 j0Var2 = j0.f45804a;
                    Trace.endSection();
                    return false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getExecutedNestedPrefetch() {
                return this.executedNestedPrefetch;
            }

            public final void e(boolean z11) {
                this.executedNestedPrefetch = z11;
            }
        }

        public /* synthetic */ a(C3701u2 c3701u2, int i11, long j11, C3705v2 c3705v2, InterfaceC3616a3 interfaceC3616a3, l lVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(c3701u2, i11, j11, c3705v2, interfaceC3616a3, lVar);
        }

        private final void h() {
            C2409j2.a aVar = this.pausedPrecomposition;
            if (aVar != null) {
                aVar.cancel();
            }
            this.pausedPrecomposition = null;
            C2409j2.b bVar = this.precomposeHandle;
            if (bVar != null) {
                bVar.d();
            }
            this.precomposeHandle = null;
            this.nestedPrefetchController = null;
        }

        private final boolean i(InterfaceC3713x2 interfaceC3713x2) {
            n6.a.a("compose:lazy:prefetch:execute:item", getIndex());
            InterfaceC3671n0 interfaceC3671n0Invoke = C3701u2.this.itemContentFactory.d().invoke();
            if (!this.isCanceled) {
                int iA = interfaceC3671n0Invoke.a();
                int index = getIndex();
                if (index >= 0 && index < iA) {
                    Object objD = interfaceC3671n0Invoke.d(getIndex());
                    Object obj = this.keyUsedForComposition;
                    if (obj != null && !s.e(objD, obj)) {
                        h();
                        return false;
                    }
                    Object objF = interfaceC3671n0Invoke.f(getIndex());
                    C3622c c3622cA = this.prefetchMetrics.a(objF);
                    boolean zJ = j();
                    p(interfaceC3713x2.a());
                    if (!j()) {
                        if (q0.isPausableCompositionInPrefetchEnabled) {
                            if (s(this.availableTimeNanos, c3622cA.getResumeTimeNanos() + c3622cA.getPauseTimeNanos())) {
                                Trace.beginSection("compose:lazy:prefetch:compose");
                                try {
                                    n(interfaceC3713x2, objD, objF, c3622cA);
                                    j0 j0Var = j0.f45804a;
                                } finally {
                                }
                            }
                        } else if (s(this.availableTimeNanos, c3622cA.getCompositionTimeNanos())) {
                            Trace.beginSection("compose:lazy:prefetch:compose");
                            try {
                                l(objD, objF);
                                j0 j0Var2 = j0.f45804a;
                                Trace.endSection();
                                t();
                                c3622cA.k(this.elapsedTimeNanos);
                            } finally {
                            }
                        }
                        if (!j()) {
                            return true;
                        }
                    }
                    if (this.pausedPrecomposition != null) {
                        if (!s(this.availableTimeNanos, c3622cA.getApplyTimeNanos())) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:apply");
                        try {
                            k();
                            j0 j0Var3 = j0.f45804a;
                            Trace.endSection();
                            t();
                            c3622cA.j(this.elapsedTimeNanos);
                        } finally {
                        }
                    }
                    if (!this.hasResolvedNestedPrefetches) {
                        if (this.availableTimeNanos <= 0) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                        try {
                            this.nestedPrefetchController = q();
                            this.hasResolvedNestedPrefetches = true;
                            j0 j0Var4 = j0.f45804a;
                        } finally {
                        }
                    }
                    C1267a c1267a = this.nestedPrefetchController;
                    if (c1267a != null ? c1267a.c(interfaceC3713x2, c3622cA.getNestedPrefetchCount(), this.isUrgent) : false) {
                        return true;
                    }
                    C1267a c1267a2 = this.nestedPrefetchController;
                    if (c1267a2 != null && c1267a2.getExecutedNestedPrefetch()) {
                        t();
                        n6.a.a("compose:lazy:prefetch:execute:item", getIndex());
                        C1267a c1267a3 = this.nestedPrefetchController;
                        if (c1267a3 != null) {
                            c1267a3.e(false);
                        }
                    }
                    c cVar = this.premeasureConstraints;
                    if (!this.isMeasured && cVar != null) {
                        if ((C3701u2.this.getShouldPauseBetweenPrecompositionAndPremeasure() && !zJ) || !s(this.availableTimeNanos, c3622cA.getMeasureTimeNanos())) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:measure");
                        try {
                            m(cVar.getValue());
                            j0 j0Var5 = j0.f45804a;
                            Trace.endSection();
                            t();
                            c3622cA.l(this.elapsedTimeNanos);
                            l<C3660k1.c, j0> lVar = this.onItemPremeasured;
                            if (lVar != null) {
                                lVar.invoke(this);
                            }
                        } finally {
                        }
                    }
                    C1267a c1267a4 = this.nestedPrefetchController;
                    if (this.isMeasured && this.hasResolvedNestedPrefetches && c1267a4 != null) {
                        int iA2 = c1267a4.a();
                        c3622cA.m(iA2);
                        if (c1267a4.b() < iA2) {
                            c3622cA.c();
                        }
                    }
                    return false;
                }
            }
            h();
            return false;
        }

        private final boolean j() {
            C2409j2.a aVar;
            return this.isApplied || ((aVar = this.pausedPrecomposition) != null && aVar.getIsComplete());
        }

        private final void k() {
            C2409j2.a aVar = this.pausedPrecomposition;
            if (aVar == null) {
                throw new IllegalArgumentException("Nothing to apply!");
            }
            this.precomposeHandle = aVar.apply();
            this.pausedPrecomposition = null;
            this.isApplied = true;
        }

        private final void l(Object key, Object contentType) {
            if (!(this.precomposeHandle == null)) {
                e.a("Request was already composed!");
            }
            p<InterfaceC3901q, Integer, j0> pVarB = C3701u2.this.itemContentFactory.b(getIndex(), key, contentType);
            this.keyUsedForComposition = key;
            this.precomposeHandle = C3701u2.this.subcomposeLayoutState.j(key, pVarB);
            this.isApplied = true;
        }

        private final void m(long constraints) {
            if (this.isCanceled) {
                e.a("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.isMeasured) {
                e.a("Request was already measured!");
            }
            this.isMeasured = true;
            C2409j2.b bVar = this.precomposeHandle;
            if (bVar == null) {
                e.b("performComposition() must be called before performMeasure()");
                throw new KotlinNothingValueException();
            }
            int iC = bVar.c();
            for (int i11 = 0; i11 < iC; i11++) {
                bVar.f(i11, constraints);
            }
        }

        private final void n(InterfaceC3713x2 interfaceC3713x2, Object obj, Object obj2, final C3622c c3622c) {
            C2409j2.a aVarD = this.pausedPrecomposition;
            if (aVarD == null) {
                C3701u2 c3701u2 = C3701u2.this;
                aVarD = c3701u2.subcomposeLayoutState.d(obj, c3701u2.itemContentFactory.b(getIndex(), obj, obj2));
                this.pausedPrecomposition = aVarD;
                this.keyUsedForComposition = obj;
            }
            this.pauseRequested = false;
            while (!aVarD.getIsComplete() && !this.pauseRequested) {
                aVarD.b(new InterfaceC3885n4() { // from class: x2.t2
                    @Override // kotlin.InterfaceC3885n4
                    public final boolean a() {
                        return C3701u2.a.o(this.f85552a, c3622c);
                    }
                });
            }
            t();
            if (this.pauseRequested) {
                c3622c.n(this.elapsedTimeNanos);
            } else {
                c3622c.o(this.elapsedTimeNanos);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean o(a aVar, C3622c c3622c) {
            if (!aVar.pauseRequested) {
                aVar.t();
                c3622c.o(aVar.elapsedTimeNanos);
                aVar.pauseRequested = !aVar.s(aVar.availableTimeNanos, c3622c.getResumeTimeNanos() + c3622c.getPauseTimeNanos());
            }
            return aVar.pauseRequested;
        }

        private final void p(long availableTimeNanos) {
            this.availableTimeNanos = availableTimeNanos;
            this.startTime = w.a.f90095a.b();
            this.elapsedTimeNanos = 0L;
            n6.a.a("compose:lazy:prefetch:available_time_nanos", availableTimeNanos);
        }

        private final C1267a q() {
            C2409j2.b bVar = this.precomposeHandle;
            if (bVar == null) {
                e.b("Should precompose before resolving nested prefetch states");
                throw new KotlinNothingValueException();
            }
            final n0 n0Var = new n0();
            bVar.g("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new l() { // from class: x2.s2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3701u2.a.r(n0Var, (i2) obj);
                }
            });
            List list = (List) n0Var.f45123a;
            if (list != null) {
                return new C1267a(list);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final h2 r(n0 n0Var, i2 i2Var) {
            T t11;
            s.g(i2Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
            C3660k1 c3660k1Z2 = ((C3641f3) i2Var).getPrefetchState();
            List list = (List) n0Var.f45123a;
            if (list != null) {
                list.add(c3660k1Z2);
                t11 = list;
            } else {
                t11 = u.t(c3660k1Z2);
            }
            n0Var.f45123a = t11;
            return h2.SkipSubtreeAndContinueTraversal;
        }

        private final boolean s(long available, long average) {
            if (this.isUrgent) {
                average = 0;
            }
            return available > average;
        }

        private final void t() {
            long jB = w.a.f90095a.b();
            long jY = b.y(w.a.C1321a.k(jB, this.startTime));
            this.elapsedTimeNanos = jY;
            long j11 = this.availableTimeNanos - jY;
            this.availableTimeNanos = j11;
            this.startTime = jB;
            n6.a.a("compose:lazy:prefetch:available_time_nanos", j11);
        }

        @Override // kotlin.C3660k1.b
        public void a() {
            this.isUrgent = true;
        }

        @Override // kotlin.InterfaceC3709w2
        public boolean b(InterfaceC3713x2 interfaceC3713x2) {
            boolean zI;
            if (!C3701u2.this.isStateActive) {
                return false;
            }
            if (this.isUrgent) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zI = i(interfaceC3713x2);
                } finally {
                    Trace.endSection();
                }
            } else {
                zI = i(interfaceC3713x2);
            }
            n6.a.a("compose:lazy:prefetch:execute:item", -1L);
            return zI;
        }

        @Override // kotlin.C3660k1.c
        public int c() {
            C2409j2.b bVar = this.precomposeHandle;
            if (bVar != null) {
                return bVar.c();
            }
            return 0;
        }

        @Override // kotlin.C3660k1.b
        public void cancel() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            h();
        }

        @Override // kotlin.C3660k1.c
        public long e(int placeableIndex) {
            C2409j2.b bVar = this.precomposeHandle;
            return bVar != null ? bVar.e(placeableIndex) : l6.s.INSTANCE.a();
        }

        @Override // kotlin.C3660k1.c
        public int getIndex() {
            return this.index;
        }

        public String toString() {
            return "HandleAndRequestImpl { index = " + getIndex() + ", constraints = " + this.premeasureConstraints + ", isComposed = " + j() + ", isMeasured = " + this.isMeasured + ", isCanceled = " + this.isCanceled + " }";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i11, C3705v2 c3705v2, InterfaceC3616a3 interfaceC3616a3, l<? super C3660k1.c, j0> lVar) {
            this.index = i11;
            this.prefetchMetrics = c3705v2;
            this.priorityPrefetchScheduler = interfaceC3616a3;
            this.onItemPremeasured = lVar;
            this.startTime = w.a.f90095a.b();
        }

        private a(C3701u2 c3701u2, int i11, long j11, C3705v2 c3705v2, InterfaceC3616a3 interfaceC3616a3, l<? super C3660k1.c, j0> lVar) {
            this(i11, c3705v2, interfaceC3616a3, lVar);
            this.premeasureConstraints = c.a(j11);
        }
    }

    public C3701u2(C3655j0 c3655j0, C2409j2 c2409j2, InterfaceC3717y2 interfaceC3717y2) {
        this.itemContentFactory = c3655j0;
        this.subcomposeLayoutState = c2409j2;
        this.executor = interfaceC3717y2;
    }

    public final InterfaceC3709w2 d(int index, C3705v2 prefetchMetrics) {
        InterfaceC3717y2 interfaceC3717y2 = this.executor;
        return new a(index, prefetchMetrics, interfaceC3717y2 instanceof InterfaceC3616a3 ? (InterfaceC3616a3) interfaceC3717y2 : null, null);
    }

    public final void e(InterfaceC3717y2 interfaceC3717y2, InterfaceC3709w2 interfaceC3709w2, boolean z11) {
        if (!(interfaceC3717y2 instanceof InterfaceC3616a3)) {
            interfaceC3717y2.a(interfaceC3709w2);
        } else if (z11) {
            ((InterfaceC3616a3) interfaceC3717y2).c(interfaceC3709w2);
        } else {
            ((InterfaceC3616a3) interfaceC3717y2).b(interfaceC3709w2);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldPauseBetweenPrecompositionAndPremeasure() {
        return this.shouldPauseBetweenPrecompositionAndPremeasure;
    }

    public final void g() {
        this.isStateActive = false;
    }

    public final C3660k1.b h(int index, long constraints, C3705v2 prefetchMetrics, boolean isHighPriority, l<? super C3660k1.c, j0> onItemPremeasured) {
        InterfaceC3717y2 interfaceC3717y2 = this.executor;
        a aVar = new a(this, index, constraints, prefetchMetrics, interfaceC3717y2 instanceof InterfaceC3616a3 ? (InterfaceC3616a3) interfaceC3717y2 : null, onItemPremeasured, null);
        e(this.executor, aVar, isHighPriority);
        n6.a.a("compose:lazy:schedule_prefetch:index", index);
        return aVar;
    }
}
