package nv;

import com.adyen.threeds2.R;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: PipelineUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\f\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\n\u0010\u000b\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lnv/d0;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/util/Comparator;", "Lpv/h;", "Lkotlin/Comparator;", "a", "()Ljava/util/Comparator;", "b", "Lnv/d0$a;", "Lnv/d0$b;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d0 {

    /* JADX INFO: compiled from: PipelineUtil.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnv/d0$a;", "Lnv/d0;", "Lcom/google/firebase/firestore/a0;", "pipeline", "Lcom/google/firebase/firestore/a0;", "b", "()Lcom/google/firebase/firestore/a0;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class a extends d0 {
        public final com.google.firebase.firestore.a0 b() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: PipelineUtil.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnv/d0$b;", "Lnv/d0;", "Lnv/b0;", "query", "Lnv/b0;", "b", "()Lnv/b0;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class b extends d0 {
        public final b0 b() {
            throw null;
        }
    }

    private d0() {
    }

    public final Comparator<pv.h> a() {
        if (this instanceof a) {
            return ((a) this).b().e();
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        Comparator<pv.h> comparatorB = ((b) this).b().b();
        kotlin.jvm.internal.s.h(comparatorB, "comparator(...)");
        return comparatorB;
    }

    public String toString() {
        if (this instanceof a) {
            return ((a) this).b().c();
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        String string = ((b) this).b().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }
}
