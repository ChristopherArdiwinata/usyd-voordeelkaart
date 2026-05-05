package b1;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CameraIdentifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028G¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058G¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001c"}, d2 = {"Lb1/o;", "", "", "", "cameraIds", "Li1/f1;", "compatibilityId", "<init>", "(Ljava/util/List;Li1/f1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "getCameraIds", "()Ljava/util/List;", "b", "Li1/f1;", "getCompatibilityId", "()Li1/f1;", "c", "internalId", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> cameraIds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i1.f1 compatibilityId;

    /* JADX INFO: renamed from: b1.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraIdentifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lb1/o$a;", "", "<init>", "()V", "", "", "cameraIds", "Li1/f1;", "compatibilityId", "Lb1/o;", "c", "(Ljava/util/List;Li1/f1;)Lb1/o;", "primaryCameraId", "secondaryCameraId", "b", "(Ljava/lang/String;Ljava/lang/String;Li1/f1;)Lb1/o;", "Li1/d;", "primaryInfo", "secondaryInfo", "e", "(Li1/d;Li1/d;)Lb1/o;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ o d(Companion companion, String str, String str2, i1.f1 f1Var, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 4) != 0) {
                f1Var = null;
            }
            return companion.b(str, str2, f1Var);
        }

        public final o a(String primaryCameraId) {
            kotlin.jvm.internal.s.i(primaryCameraId, "primaryCameraId");
            return d(this, primaryCameraId, null, null, 6, null);
        }

        public final o b(String primaryCameraId, String secondaryCameraId, i1.f1 compatibilityId) {
            kotlin.jvm.internal.s.i(primaryCameraId, "primaryCameraId");
            List<String> listT = kotlin.collections.u.t(primaryCameraId);
            if (secondaryCameraId != null) {
                listT.add(secondaryCameraId);
            }
            return c(listT, compatibilityId);
        }

        public final o c(List<String> cameraIds, i1.f1 compatibilityId) {
            kotlin.jvm.internal.s.i(cameraIds, "cameraIds");
            return new o(cameraIds, compatibilityId, null);
        }

        public final o e(i1.d primaryInfo, i1.d secondaryInfo) {
            kotlin.jvm.internal.s.i(primaryInfo, "primaryInfo");
            String strF = secondaryInfo != null ? secondaryInfo.f() : null;
            i1.f1 f1VarA0 = primaryInfo.s().a0();
            kotlin.jvm.internal.s.h(f1VarA0, "getCompatibilityId(...)");
            String strF2 = primaryInfo.f();
            kotlin.jvm.internal.s.h(strF2, "getCameraId(...)");
            return b(strF2, strF, f1VarA0);
        }

        private Companion() {
        }
    }

    public /* synthetic */ o(List list, i1.f1 f1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, f1Var);
    }

    public static final o a(String str) {
        return INSTANCE.a(str);
    }

    public static final o b(i1.d dVar, i1.d dVar2) {
        return INSTANCE.e(dVar, dVar2);
    }

    public final String c() {
        n7.g.j(this.cameraIds.size() == 1, "getInternalId() is only available for single-camera identifiers.");
        return (String) kotlin.collections.u.s0(this.cameraIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof o)) {
            return false;
        }
        o oVar = (o) other;
        return kotlin.jvm.internal.s.e(this.cameraIds, oVar.cameraIds) && kotlin.jvm.internal.s.e(this.compatibilityId, oVar.compatibilityId);
    }

    public int hashCode() {
        int iHashCode = this.cameraIds.hashCode() * 31;
        i1.f1 f1Var = this.compatibilityId;
        return iHashCode + (f1Var != null ? f1Var.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "CameraIdentifier{cameraIds="
            r0.append(r1)
            java.util.List<java.lang.String> r2 = r11.cameraIds
            r9 = 62
            r10 = 0
            java.lang.String r3 = ","
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r1 = kotlin.collections.u.C0(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0.append(r1)
            i1.f1 r1 = r11.compatibilityId
            if (r1 == 0) goto L34
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ", compatId="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L36
        L34:
            java.lang.String r1 = ""
        L36:
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.o.toString():java.lang.String");
    }

    private o(List<String> list, i1.f1 f1Var) {
        this.cameraIds = list;
        this.compatibilityId = f1Var;
        n7.g.b(!list.isEmpty(), "Camera ID set cannot be empty.");
    }
}
