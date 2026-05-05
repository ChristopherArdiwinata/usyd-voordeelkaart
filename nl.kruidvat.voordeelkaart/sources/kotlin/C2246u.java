package kotlin;

import com.adyen.threeds2.R;
import i2.o3;
import i2.r;
import i2.u2;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import v4.r1;
import v4.t1;
import w4.c;
import w4.k;
import z30.l;

/* JADX INFO: renamed from: h2.u, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ColorVectorConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\",\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"-\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0000*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlin/Function1;", "Lw4/c;", "Li2/u2;", "Lv4/r1;", "Li2/r;", "a", "Lz30/l;", "ColorToVector", "Lv4/r1$a;", "(Lv4/r1$a;)Lz30/l;", "VectorConverter", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2246u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<c, u2<r1, r>> f33973a = a.f33974b;

    /* JADX INFO: renamed from: h2.u$a */
    /* JADX INFO: compiled from: ColorVectorConverter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lw4/c;", "colorSpace", "Li2/u2;", "Lv4/r1;", "Li2/r;", "a", "(Lw4/c;)Li2/u2;"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<c, u2<r1, r>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33974b = new a();

        /* JADX INFO: renamed from: h2.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ColorVectorConverter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv4/r1;", "color", "Li2/r;", "a", "(J)Li2/r;"}, k = 3, mv = {2, 0, 0})
        static final class C0474a extends u implements l<r1, r> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0474a f33975b = new C0474a();

            C0474a() {
                super(1);
            }

            public final r a(long j11) {
                long jL = r1.l(j11, k.f82934a.D());
                return new r(r1.q(jL), r1.u(jL), r1.t(jL), r1.r(jL));
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ r invoke(r1 r1Var) {
                return a(r1Var.getValue());
            }
        }

        /* JADX INFO: renamed from: h2.u$a$b */
        /* JADX INFO: compiled from: ColorVectorConverter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li2/r;", "vector", "Lv4/r1;", "a", "(Li2/r;)J"}, k = 3, mv = {2, 0, 0})
        static final class b extends u implements l<r, r1> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f33976b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c cVar) {
                super(1);
                this.f33976b = cVar;
            }

            public final long a(r rVar) {
                float v22 = rVar.getV2();
                if (v22 < 0.0f) {
                    v22 = 0.0f;
                }
                if (v22 > 1.0f) {
                    v22 = 1.0f;
                }
                float v32 = rVar.getV3();
                if (v32 < -0.5f) {
                    v32 = -0.5f;
                }
                if (v32 > 0.5f) {
                    v32 = 0.5f;
                }
                float v42 = rVar.getV4();
                float f11 = v42 >= -0.5f ? v42 : -0.5f;
                float f12 = f11 <= 0.5f ? f11 : 0.5f;
                float v12 = rVar.getV1();
                float f13 = v12 >= 0.0f ? v12 : 0.0f;
                return r1.l(t1.a(v22, v32, f12, f13 <= 1.0f ? f13 : 1.0f, k.f82934a.D()), this.f33976b);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ r1 invoke(r rVar) {
                return r1.j(a(rVar));
            }
        }

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u2<r1, r> invoke(c cVar) {
            return o3.K(C0474a.f33975b, new b(cVar));
        }
    }

    public static final l<c, u2<r1, r>> a(r1.Companion companion) {
        return f33973a;
    }
}
