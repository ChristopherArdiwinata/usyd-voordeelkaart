package ww;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import w70.b2;
import w70.f2;
import w70.l0;
import w70.q2;
import w70.v2;

/* JADX INFO: renamed from: ww.v, reason: from toString */
/* JADX INFO: compiled from: SessionData.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0002\u001c\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0015¨\u0006!"}, d2 = {"Lww/v;", "", "", "pid", "", "uuid", "<init>", "(ILjava/lang/String;)V", "seen0", "Lw70/q2;", "serializationConstructorMarker", "(IILjava/lang/String;Lw70/q2;)V", "self", "Lv70/d;", "output", "Lu70/f;", "serialDesc", "Ll30/j0;", "c", "(Lww/v;Lv70/d;Lu70/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/String;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@s70.h
public final /* data */ class ProcessData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int pid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String uuid;

    /* JADX INFO: renamed from: ww.v$a */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/ProcessData.$serializer", "Lw70/l0;", "Lww/v;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lww/v;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lww/v;", "", "Ls70/b;", "f", "()[Ls70/b;", "Lu70/f;", "descriptor", "Lu70/f;", "a", "()Lu70/f;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @l30.e
    public /* synthetic */ class a implements w70.l0<ProcessData> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f84906a;
        private static final u70.f descriptor;

        static {
            a aVar = new a();
            f84906a = aVar;
            f2 f2Var = new f2("com.google.firebase.sessions.ProcessData", aVar, 2);
            f2Var.o("pid", false);
            f2Var.o("uuid", false);
            descriptor = f2Var;
        }

        private a() {
        }

        @Override // s70.b, s70.i, s70.a
        /* JADX INFO: renamed from: a */
        public final u70.f getDescriptor() {
            return descriptor;
        }

        @Override // w70.l0
        public s70.b<?>[] c() {
            return l0.a.a(this);
        }

        @Override // w70.l0
        public final s70.b<?>[] f() {
            return new s70.b[]{w70.v0.f83416a, v2.f83420a};
        }

        @Override // s70.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final ProcessData d(v70.e decoder) {
            int iZ;
            String strG;
            int i11;
            kotlin.jvm.internal.s.i(decoder, "decoder");
            u70.f fVar = descriptor;
            v70.c cVarD = decoder.d(fVar);
            q2 q2Var = null;
            if (cVarD.k()) {
                iZ = cVarD.z(fVar, 0);
                strG = cVarD.g(fVar, 1);
                i11 = 3;
            } else {
                boolean z11 = true;
                iZ = 0;
                int i12 = 0;
                String strG2 = null;
                while (z11) {
                    int iC = cVarD.C(fVar);
                    if (iC == -1) {
                        z11 = false;
                    } else if (iC == 0) {
                        iZ = cVarD.z(fVar, 0);
                        i12 |= 1;
                    } else {
                        if (iC != 1) {
                            throw new UnknownFieldException(iC);
                        }
                        strG2 = cVarD.g(fVar, 1);
                        i12 |= 2;
                    }
                }
                strG = strG2;
                i11 = i12;
            }
            cVarD.a(fVar);
            return new ProcessData(i11, iZ, strG, q2Var);
        }

        @Override // s70.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final void e(v70.f encoder, ProcessData value) {
            kotlin.jvm.internal.s.i(encoder, "encoder");
            kotlin.jvm.internal.s.i(value, "value");
            u70.f fVar = descriptor;
            v70.d dVarD = encoder.d(fVar);
            ProcessData.c(value, dVarD, fVar);
            dVarD.a(fVar);
        }
    }

    /* JADX INFO: renamed from: ww.v$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lww/v$b;", "", "<init>", "()V", "Ls70/b;", "Lww/v;", "serializer", "()Ls70/b;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        private Companion() {
        }

        public final s70.b<ProcessData> serializer() {
            return a.f84906a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ProcessData(int i11, int i12, String str, q2 q2Var) {
        if (3 != (i11 & 3)) {
            b2.a(i11, 3, a.f84906a.getDescriptor());
        }
        this.pid = i12;
        this.uuid = str;
    }

    public static final /* synthetic */ void c(ProcessData self, v70.d output, u70.f serialDesc) {
        output.q(serialDesc, 0, self.pid);
        output.G(serialDesc, 1, self.uuid);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPid() {
        return this.pid;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessData)) {
            return false;
        }
        ProcessData processData = (ProcessData) other;
        return this.pid == processData.pid && kotlin.jvm.internal.s.e(this.uuid, processData.uuid);
    }

    public int hashCode() {
        return (Integer.hashCode(this.pid) * 31) + this.uuid.hashCode();
    }

    public String toString() {
        return "ProcessData(pid=" + this.pid + ", uuid=" + this.uuid + ')';
    }

    public ProcessData(int i11, String uuid) {
        kotlin.jvm.internal.s.i(uuid, "uuid");
        this.pid = i11;
        this.uuid = uuid;
    }
}
