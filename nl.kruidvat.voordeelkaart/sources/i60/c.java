package i60;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.b;
import p40.g1;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends s40.i implements b {
    private final o50.e X;
    private final q50.d Y;
    private final q50.h Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final q50.j f36715d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private final s f36716s1;

    public /* synthetic */ c(p40.e eVar, p40.l lVar, q40.h hVar, boolean z11, b.a aVar, o50.e eVar2, q50.d dVar, q50.h hVar2, q50.j jVar, s sVar, g1 g1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, lVar, hVar, z11, aVar, eVar2, dVar, hVar2, jVar, sVar, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : g1Var);
    }

    @Override // i60.t
    public q50.h A() {
        return this.Z;
    }

    @Override // i60.t
    public q50.d F() {
        return this.Y;
    }

    @Override // i60.t
    public s G() {
        return this.f36716s1;
    }

    @Override // s40.s, p40.d0
    public boolean X() {
        return false;
    }

    @Override // s40.s, p40.z
    public boolean h() {
        return false;
    }

    @Override // s40.s, p40.z
    public boolean isSuspend() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.i
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c n1(p40.m newOwner, p40.z zVar, b.a kind, t50.f fVar, q40.h annotations, g1 source) {
        kotlin.jvm.internal.s.i(newOwner, "newOwner");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(annotations, "annotations");
        kotlin.jvm.internal.s.i(source, "source");
        c cVar = new c((p40.e) newOwner, (p40.l) zVar, annotations, this.Q, kind, c0(), F(), A(), t1(), G(), source);
        cVar.X0(P0());
        return cVar;
    }

    @Override // i60.t
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public o50.e c0() {
        return this.X;
    }

    public q50.j t1() {
        return this.f36715d1;
    }

    @Override // s40.s, p40.z
    public boolean y() {
        return false;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public c(p40.e r12, p40.l r13, q40.h r14, boolean r15, p40.b.a r16, o50.e r17, q50.d r18, q50.h r19, q50.j r20, i60.s r21, p40.g1 r22) {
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
            if (r22 != 0) goto L38
            p40.g1 r0 = p40.g1.f60915a
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L3f
        L38:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.X = r7
            r11.Y = r8
            r11.Z = r9
            r11.f36715d1 = r10
            r1 = r21
            r11.f36716s1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i60.c.<init>(p40.e, p40.l, q40.h, boolean, p40.b$a, o50.e, q50.d, q50.h, q50.j, i60.s, p40.g1):void");
    }
}
