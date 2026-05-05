package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.InterfaceC2398h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.h1;
import o4.m;
import t4.g;

/* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a;\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lt4/o0;", "Lt4/g;", "direction", "Lu4/g;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "t", "(Lt4/o0;ILu4/g;Lz30/l;)Ljava/lang/Boolean;", "k", "(Lt4/o0;ILz30/l;)Z", "focusedItem", "l", "(Lt4/o0;Lu4/g;ILz30/l;)Z", "r", "Ln5/j;", "Lb4/c;", "accessibleChildren", "Ll30/j0;", "i", "(Ln5/j;Lb4/c;)V", "focusRect", "j", "(Lb4/c;Lu4/g;I)Lt4/o0;", "proposedCandidate", "currentCandidate", "focusedRect", "m", "(Lu4/g;Lu4/g;Lu4/g;I)Z", "source", "rect1", "rect2", "c", "s", "(Lu4/g;)Lu4/g;", "h", "b", "(Lt4/o0;)Lt4/o0;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 {

    /* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71013a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71013a = iArr;
        }
    }

    /* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/h$a;", "", "a", "(Ll5/h$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<InterfaceC2398h.a, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f71014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0 f71015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u4.g f71016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f71017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<o0, Boolean> f71018f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o0 o0Var, o0 o0Var2, u4.g gVar, int i11, z30.l<? super o0, Boolean> lVar) {
            super(1);
            this.f71014b = o0Var;
            this.f71015c = o0Var2;
            this.f71016d = gVar;
            this.f71017e = i11;
            this.f71018f = lVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC2398h.a aVar) {
            if (this.f71014b != n5.k.r(this.f71015c).getFocusOwner().m()) {
                return Boolean.TRUE;
            }
            boolean zR = w0.r(this.f71015c, this.f71016d, this.f71017e, this.f71018f);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final o0 b(o0 o0Var) {
        if (o0Var.d0() != l0.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        o0 o0VarB = r0.b(o0Var);
        if (o0VarB != null) {
            return o0VarB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(u4.g gVar, u4.g gVar2, u4.g gVar3, int i11) {
        if (d(gVar3, i11, gVar) || !d(gVar2, i11, gVar)) {
            return false;
        }
        if (!e(gVar3, i11, gVar)) {
            return true;
        }
        g.Companion companion = g.INSTANCE;
        return g.l(i11, companion.d()) || g.l(i11, companion.g()) || f(gVar2, i11, gVar) < g(gVar3, i11, gVar);
    }

    private static final boolean d(u4.g gVar, int i11, u4.g gVar2) {
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.d()) || g.l(i11, companion.g())) {
            return gVar.getBottom() > gVar2.getTop() && gVar.getTop() < gVar2.getBottom();
        }
        if (g.l(i11, companion.h()) || g.l(i11, companion.a())) {
            return gVar.getRight() > gVar2.getLeft() && gVar.getLeft() < gVar2.getRight();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    private static final boolean e(u4.g gVar, int i11, u4.g gVar2) {
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.d())) {
            return gVar2.getLeft() >= gVar.getRight();
        }
        if (g.l(i11, companion.g())) {
            return gVar2.getRight() <= gVar.getLeft();
        }
        if (g.l(i11, companion.h())) {
            return gVar2.getTop() >= gVar.getBottom();
        }
        if (g.l(i11, companion.a())) {
            return gVar2.getBottom() <= gVar.getTop();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float f(u4.g r2, int r3, u4.g r4) {
        /*
            t4.g$a r0 = t4.g.INSTANCE
            int r1 = r0.d()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.getLeft()
            float r2 = r2.getRight()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.getLeft()
            float r3 = r4.getRight()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.getTop()
            float r2 = r2.getBottom()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = t4.g.l(r3, r0)
            if (r3 == 0) goto L58
            float r2 = r2.getTop()
            float r3 = r4.getBottom()
            goto L28
        L51:
            r2 = 0
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L57
            return r2
        L57:
            return r3
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.w0.f(u4.g, int, u4.g):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float g(u4.g r2, int r3, u4.g r4) {
        /*
            t4.g$a r0 = t4.g.INSTANCE
            int r1 = r0.d()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.getLeft()
            float r2 = r2.getLeft()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.getRight()
            float r3 = r4.getRight()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.getTop()
            float r2 = r2.getTop()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = t4.g.l(r3, r0)
            if (r3 == 0) goto L59
            float r2 = r2.getBottom()
            float r3 = r4.getBottom()
            goto L28
        L51:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L58
            return r2
        L58:
            return r3
        L59:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.w0.g(u4.g, int, u4.g):float");
    }

    private static final u4.g h(u4.g gVar) {
        return new u4.g(gVar.getRight(), gVar.getBottom(), gVar.getRight(), gVar.getBottom());
    }

    private static final void i(n5.j jVar, b4.c<o0> cVar) {
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!jVar.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar2 = new b4.c(new m.c[16], 0);
        m.c child = jVar.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar2, jVar.getNode(), false);
        } else {
            cVar2.b(child);
        }
        while (cVar2.getSize() != 0) {
            m.c cVarJ = (m.c) cVar2.r(cVar2.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar2, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                o0 o0Var = (o0) cVarJ;
                                if (o0Var.getIsAttached() && !n5.k.q(o0Var).getIsDeactivated()) {
                                    if (o0Var.g3().getCanFocus()) {
                                        cVar.b(o0Var);
                                    } else {
                                        i(o0Var, cVar);
                                    }
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar3.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
    }

    private static final o0 j(b4.c<o0> cVar, u4.g gVar, int i11) {
        u4.g gVarQ;
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.d())) {
            gVarQ = gVar.q((gVar.getRight() - gVar.getLeft()) + 1, 0.0f);
        } else if (g.l(i11, companion.g())) {
            gVarQ = gVar.q(-((gVar.getRight() - gVar.getLeft()) + 1), 0.0f);
        } else if (g.l(i11, companion.h())) {
            gVarQ = gVar.q(0.0f, (gVar.getBottom() - gVar.getTop()) + 1);
        } else {
            if (!g.l(i11, companion.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarQ = gVar.q(0.0f, -((gVar.getBottom() - gVar.getTop()) + 1));
        }
        o0[] o0VarArr = cVar.content;
        int size = cVar.getSize();
        o0 o0Var = null;
        for (int i12 = 0; i12 < size; i12++) {
            o0 o0Var2 = o0VarArr[i12];
            if (r0.g(o0Var2)) {
                u4.g gVarD = r0.d(o0Var2);
                if (m(gVarD, gVarQ, gVar, i11)) {
                    o0Var = o0Var2;
                    gVarQ = gVarD;
                }
            }
        }
        return o0Var;
    }

    public static final boolean k(o0 o0Var, int i11, z30.l<? super o0, Boolean> lVar) {
        u4.g gVarS;
        b4.c cVar = new b4.c(new o0[16], 0);
        i(o0Var, cVar);
        if (cVar.getSize() <= 1) {
            o0 o0Var2 = (o0) (cVar.getSize() == 0 ? null : cVar.content[0]);
            if (o0Var2 != null) {
                return lVar.invoke(o0Var2).booleanValue();
            }
            return false;
        }
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.b())) {
            i11 = companion.g();
        }
        if (g.l(i11, companion.g()) || g.l(i11, companion.a())) {
            gVarS = s(r0.d(o0Var));
        } else {
            if (!g.l(i11, companion.d()) && !g.l(i11, companion.h())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = h(r0.d(o0Var));
        }
        o0 o0VarJ = j(cVar, gVarS, i11);
        if (o0VarJ != null) {
            return lVar.invoke(o0VarJ).booleanValue();
        }
        return false;
    }

    private static final boolean l(o0 o0Var, u4.g gVar, int i11, z30.l<? super o0, Boolean> lVar) {
        if (r(o0Var, gVar, i11, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) t4.a.a(o0Var, i11, new b(n5.k.r(o0Var).getFocusOwner().m(), o0Var, gVar, i11, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(u4.g gVar, u4.g gVar2, u4.g gVar3, int i11) {
        if (!n(gVar, i11, gVar3)) {
            return false;
        }
        if (n(gVar2, i11, gVar3) && !c(gVar3, gVar, gVar2, i11)) {
            return !c(gVar3, gVar2, gVar, i11) && q(i11, gVar3, gVar) < q(i11, gVar3, gVar2);
        }
        return true;
    }

    private static final boolean n(u4.g gVar, int i11, u4.g gVar2) {
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.d())) {
            return (gVar2.getRight() > gVar.getRight() || gVar2.getLeft() >= gVar.getRight()) && gVar2.getLeft() > gVar.getLeft();
        }
        if (g.l(i11, companion.g())) {
            return (gVar2.getLeft() < gVar.getLeft() || gVar2.getRight() <= gVar.getLeft()) && gVar2.getRight() < gVar.getRight();
        }
        if (g.l(i11, companion.h())) {
            return (gVar2.getBottom() > gVar.getBottom() || gVar2.getTop() >= gVar.getBottom()) && gVar2.getTop() > gVar.getTop();
        }
        if (g.l(i11, companion.a())) {
            return (gVar2.getTop() < gVar.getTop() || gVar2.getBottom() <= gVar.getTop()) && gVar2.getBottom() < gVar.getBottom();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float o(u4.g r2, int r3, u4.g r4) {
        /*
            t4.g$a r0 = t4.g.INSTANCE
            int r1 = r0.d()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.getLeft()
            float r2 = r2.getRight()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.getLeft()
            float r3 = r4.getRight()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = t4.g.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.getTop()
            float r2 = r2.getBottom()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = t4.g.l(r3, r0)
            if (r3 == 0) goto L58
            float r2 = r2.getTop()
            float r3 = r4.getBottom()
            goto L28
        L51:
            r2 = 0
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L57
            return r2
        L57:
            return r3
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.w0.o(u4.g, int, u4.g):float");
    }

    private static final float p(u4.g gVar, int i11, u4.g gVar2) {
        float f11;
        float f12;
        float top;
        float bottom;
        float top2;
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.d()) || g.l(i11, companion.g())) {
            float top3 = gVar2.getTop();
            float bottom2 = gVar2.getBottom() - gVar2.getTop();
            f11 = 2;
            f12 = top3 + (bottom2 / f11);
            top = gVar.getTop();
            bottom = gVar.getBottom();
            top2 = gVar.getTop();
        } else {
            if (!g.l(i11, companion.h()) && !g.l(i11, companion.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float left = gVar2.getLeft();
            float right = gVar2.getRight() - gVar2.getLeft();
            f11 = 2;
            f12 = left + (right / f11);
            top = gVar.getLeft();
            bottom = gVar.getRight();
            top2 = gVar.getLeft();
        }
        return f12 - (top + ((bottom - top2) / f11));
    }

    private static final long q(int i11, u4.g gVar, u4.g gVar2) {
        long jO = (long) o(gVar2, i11, gVar);
        long jP = (long) p(gVar2, i11, gVar);
        return (((long) 13) * jO * jO) + (jP * jP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(o0 o0Var, u4.g gVar, int i11, z30.l<? super o0, Boolean> lVar) {
        o0 o0VarJ;
        b4.c cVar = new b4.c(new o0[16], 0);
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar2 = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar2, o0Var.getNode(), false);
        } else {
            cVar2.b(child);
        }
        while (cVar2.getSize() != 0) {
            m.c cVarJ = (m.c) cVar2.r(cVar2.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar2, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                o0 o0Var2 = (o0) cVarJ;
                                if (o0Var2.getIsAttached()) {
                                    cVar.b(o0Var2);
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i12 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar3.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar3.b(delegate);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
        while (cVar.getSize() != 0 && (o0VarJ = j(cVar, gVar, i11)) != null) {
            if (o0VarJ.g3().getCanFocus()) {
                return lVar.invoke(o0VarJ).booleanValue();
            }
            if (l(o0VarJ, gVar, i11, lVar)) {
                return true;
            }
            cVar.p(o0VarJ);
        }
        return false;
    }

    private static final u4.g s(u4.g gVar) {
        return new u4.g(gVar.getLeft(), gVar.getTop(), gVar.getLeft(), gVar.getTop());
    }

    public static final Boolean t(o0 o0Var, int i11, u4.g gVar, z30.l<? super o0, Boolean> lVar) {
        l0 l0VarD0 = o0Var.d0();
        int[] iArr = a.f71013a;
        int i12 = iArr[l0VarD0.ordinal()];
        if (i12 != 1) {
            if (i12 == 2 || i12 == 3) {
                return Boolean.valueOf(k(o0Var, i11, lVar));
            }
            if (i12 == 4) {
                return o0Var.g3().getCanFocus() ? lVar.invoke(o0Var) : gVar == null ? Boolean.valueOf(k(o0Var, i11, lVar)) : Boolean.valueOf(r(o0Var, gVar, i11, lVar));
            }
            throw new NoWhenBranchMatchedException();
        }
        o0 o0VarF = r0.f(o0Var);
        if (o0VarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i13 = iArr[o0VarF.d0().ordinal()];
        if (i13 == 1) {
            Boolean boolT = t(o0VarF, i11, gVar, lVar);
            if (!kotlin.jvm.internal.s.e(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (gVar == null) {
                gVar = r0.d(b(o0VarF));
            }
            return Boolean.valueOf(l(o0Var, gVar, i11, lVar));
        }
        if (i13 == 2 || i13 == 3) {
            if (gVar == null) {
                gVar = r0.d(o0VarF);
            }
            return Boolean.valueOf(l(o0Var, gVar, i11, lVar));
        }
        if (i13 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
