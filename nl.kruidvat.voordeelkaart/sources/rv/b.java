package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import com.google.firebase.firestore.remote.x;
import kotlin.Metadata;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0010¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lrv/b;", "Lrv/r;", "Lpv/t;", "path", "Lcom/google/firebase/firestore/remote/x;", "serializer", "Lrv/k;", "options", "<init>", "(Lpv/t;Lcom/google/firebase/firestore/remote/x;Lrv/k;)V", "", "b", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lw60/h;", "Lcx/x;", "a", "(Lcom/google/firebase/firestore/f0;)Lw60/h;", "c", "Lpv/t;", "getPath$com_google_firebase_firebase_firestore", "()Lpv/t;", "d", "Lcom/google/firebase/firestore/remote/x;", "getSerializer$com_google_firebase_firebase_firestore", "()Lcom/google/firebase/firestore/remote/x;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends r<b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pv.t path;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x serializer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(pv.t path, x serializer, k options) {
        super("collection", options, null);
        kotlin.jvm.internal.s.i(path, "path");
        kotlin.jvm.internal.s.i(serializer, "serializer");
        kotlin.jvm.internal.s.i(options, "options");
        this.path = path;
        this.serializer = serializer;
    }

    @Override // rv.r
    public w60.h<cx.x> a(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        return w60.k.t(cx.x.I0().O('/' + this.path.c()).build());
    }

    @Override // rv.r
    public String b() {
        return getName() + '(' + this.path.c() + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return kotlin.jvm.internal.s.e(this.path, bVar.path) && kotlin.jvm.internal.s.e(this.serializer.a(), bVar.serializer.a()) && kotlin.jvm.internal.s.e(getOptions(), bVar.getOptions());
    }

    public int hashCode() {
        return (((this.path.hashCode() * 31) + this.serializer.a().hashCode()) * 31) + getOptions().hashCode();
    }
}
