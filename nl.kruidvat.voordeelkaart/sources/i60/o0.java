package i60;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.b;
import p40.f1;
import p40.g1;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends s40.o0 implements b {
    private final o50.j Q;
    private final q50.d X;
    private final q50.h Y;
    private final q50.j Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final s f36772d1;

    public /* synthetic */ o0(p40.m mVar, f1 f1Var, q40.h hVar, t50.f fVar, b.a aVar, o50.j jVar, q50.d dVar, q50.h hVar2, q50.j jVar2, s sVar, g1 g1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, f1Var, hVar, fVar, aVar, jVar, dVar, hVar2, jVar2, sVar, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : g1Var);
    }

    @Override // i60.t
    public q50.h A() {
        return this.Y;
    }

    @Override // i60.t
    public q50.d F() {
        return this.X;
    }

    @Override // i60.t
    public s G() {
        return this.f36772d1;
    }

    @Override // s40.o0, s40.s
    /* JADX INFO: renamed from: K0 */
    protected s40.s n1(p40.m newOwner, p40.z zVar, b.a kind, t50.f fVar, q40.h annotations, g1 source) {
        t50.f fVar2;
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(source, "source");
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            t50.f name = getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        o0 o0Var = new o0(newOwner, f1Var, annotations, fVar2, kind, c0(), F(), A(), p1(), G(), source);
        o0Var.X0(P0());
        return o0Var;
    }

    @Override // i60.t
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public o50.j c0() {
        return this.Q;
    }

    public q50.j p1() {
        return this.Z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public o0(p40.m r12, p40.f1 r13, q40.h r14, t50.f r15, p40.b.a r16, o50.j r17, q50.d r18, q50.h r19, q50.j r20, i60.s r21, p40.g1 r22) {
        /*
            r11 = this;
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.s.i(r12, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.s.i(r14, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.s.i(r15, r0)
            java.lang.String r0 = "kind"
            r5 = r16
            kotlin.jvm.internal.s.i(r5, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.s.i(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.s.i(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.s.i(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.s.i(r10, r0)
            if (r22 != 0) goto L3d
            p40.g1 r0 = p40.g1.f60915a
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L44
        L3d:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L44:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.Q = r7
            r11.X = r8
            r11.Y = r9
            r11.Z = r10
            r1 = r21
            r11.f36772d1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i60.o0.<init>(p40.m, p40.f1, q40.h, t50.f, p40.b$a, o50.j, q50.d, q50.h, q50.j, i60.s, p40.g1):void");
    }
}
