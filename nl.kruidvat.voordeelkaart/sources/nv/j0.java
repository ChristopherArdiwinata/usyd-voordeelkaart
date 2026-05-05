package nv;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PipelineUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0015\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, d2 = {"Lnv/j0;", "", "<init>", "()V", "Lnv/h0;", "f", "()Lnv/h0;", "Lcom/google/firebase/firestore/a0;", "e", "()Lcom/google/firebase/firestore/a0;", "", "a", "()Ljava/lang/String;", "toString", "", "d", "()Z", "isTarget", "c", "isPipeline", "Lpv/t;", "b", "()Lpv/t;", "singleDocPath", "Lnv/j0$a;", "Lnv/j0$b;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class j0 {

    /* JADX INFO: renamed from: nv.j0$a, reason: from toString */
    /* JADX INFO: compiled from: PipelineUtil.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnv/j0$a;", "Lnv/j0;", "Lcom/google/firebase/firestore/a0;", "pipeline", "<init>", "(Lcom/google/firebase/firestore/a0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/firestore/a0;", "g", "()Lcom/google/firebase/firestore/a0;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class PipelineWrapper extends j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final com.google.firebase.firestore.a0 pipeline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PipelineWrapper(com.google.firebase.firestore.a0 pipeline) {
            super(null);
            kotlin.jvm.internal.s.i(pipeline, "pipeline");
            this.pipeline = pipeline;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PipelineWrapper) && kotlin.jvm.internal.s.e(this.pipeline, ((PipelineWrapper) other).pipeline);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final com.google.firebase.firestore.a0 getPipeline() {
            return this.pipeline;
        }

        public int hashCode() {
            return this.pipeline.hashCode();
        }

        @Override // nv.j0
        public String toString() {
            return "PipelineWrapper(pipeline=" + this.pipeline + ')';
        }
    }

    /* JADX INFO: renamed from: nv.j0$b, reason: from toString */
    /* JADX INFO: compiled from: PipelineUtil.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnv/j0$b;", "Lnv/j0;", "Lnv/h0;", "target", "<init>", "(Lnv/h0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lnv/h0;", "g", "()Lnv/h0;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TargetWrapper extends j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final h0 target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TargetWrapper(h0 target) {
            super(null);
            kotlin.jvm.internal.s.i(target, "target");
            this.target = target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TargetWrapper) && kotlin.jvm.internal.s.e(this.target, ((TargetWrapper) other).target);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final h0 getTarget() {
            return this.target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        @Override // nv.j0
        public String toString() {
            return "TargetWrapper(target=" + this.target + ')';
        }
    }

    public /* synthetic */ j0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline().c();
        }
        if (!(this instanceof TargetWrapper)) {
            throw new NoWhenBranchMatchedException();
        }
        String strA = ((TargetWrapper) this).getTarget().a();
        kotlin.jvm.internal.s.h(strA, "getCanonicalId(...)");
        return strA;
    }

    public final pv.t b() {
        String[] strArrA;
        if (this instanceof PipelineWrapper) {
            PipelineWrapper pipelineWrapper = (PipelineWrapper) this;
            if (a0.b(pipelineWrapper.getPipeline()) == z.DOCUMENTS && (strArrA = a0.a(pipelineWrapper.getPipeline())) != null && strArrA.length == 1) {
                return pv.t.w(strArrA[0]);
            }
            return null;
        }
        if (!(this instanceof TargetWrapper)) {
            throw new NoWhenBranchMatchedException();
        }
        TargetWrapper targetWrapper = (TargetWrapper) this;
        if (targetWrapper.getTarget().j()) {
            return targetWrapper.getTarget().g();
        }
        return null;
    }

    public final boolean c() {
        return this instanceof PipelineWrapper;
    }

    public final boolean d() {
        return this instanceof TargetWrapper;
    }

    public final com.google.firebase.firestore.a0 e() {
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type com.google.firebase.firestore.core.TargetOrPipeline.PipelineWrapper");
        return ((PipelineWrapper) this).getPipeline();
    }

    public final h0 f() {
        kotlin.jvm.internal.s.g(this, "null cannot be cast to non-null type com.google.firebase.firestore.core.TargetOrPipeline.TargetWrapper");
        return ((TargetWrapper) this).getTarget();
    }

    public String toString() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline().c();
        }
        if (!(this instanceof TargetWrapper)) {
            throw new NoWhenBranchMatchedException();
        }
        String string = ((TargetWrapper) this).getTarget().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    private j0() {
    }
}
