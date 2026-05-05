package kotlin;

import android.view.KeyEvent;
import c6.CommitTextCommand;
import c6.DeleteSurroundingTextCommand;
import c6.TextFieldValue;
import c6.i0;
import c6.j;
import c6.m;
import c6.p;
import c6.t;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f5.c;
import f5.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import o3.d2;
import o3.g2;
import o3.h3;
import x5.z3;
import z30.l;

/* JADX INFO: compiled from: TextFieldKeyInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0001\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010Q¨\u0006R"}, d2 = {"Lc3/b5;", "", "Lc3/n3;", "state", "Lo3/g2;", "selectionManager", "Lc6/t0;", "value", "", "editable", "singleLine", "Lo3/h3;", "preparedSelectionState", "Lc6/i0;", "offsetMapping", "Lc3/w6;", "undoManager", "Lc3/p2;", "keyCombiner", "Lc3/c3;", "keyMapping", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lc6/t;", "imeAction", "<init>", "(Lc3/n3;Lo3/g2;Lc6/t0;ZZLo3/h3;Lc6/i0;Lc3/w6;Lc3/p2;Lc3/c3;Lz30/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Lc6/j;", "m", "(Ljava/util/List;)V", "l", "(Lc6/j;)V", "Lf5/b;", "event", "Lc6/b;", "y", "(Landroid/view/KeyEvent;)Lc6/b;", "Lo3/d2;", "block", "n", "(Lz30/l;)V", "o", "(Landroid/view/KeyEvent;)Z", "a", "Lc3/n3;", "getState", "()Lc3/n3;", "b", "Lo3/g2;", "getSelectionManager", "()Lo3/g2;", "c", "Lc6/t0;", "getValue", "()Lc6/t0;", "d", "Z", "getEditable", "()Z", "e", "getSingleLine", "f", "Lo3/h3;", "getPreparedSelectionState", "()Lo3/h3;", "g", "Lc6/i0;", "getOffsetMapping", "()Lc6/i0;", "h", "Lc3/w6;", "getUndoManager", "()Lc3/w6;", "i", "Lc3/p2;", "j", "Lc3/c3;", "k", "Lz30/l;", "I", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n3 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g2 selectionManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextFieldValue value;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean editable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final h3 preparedSelectionState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i0 offsetMapping;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final w6 undoManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p2 keyCombiner;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final c3 keyMapping;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l<TextFieldValue, j0> onValueChange;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int imeAction;

    /* JADX INFO: compiled from: TextFieldKeyInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11583a;

        static {
            int[] iArr = new int[a3.values().length];
            try {
                iArr[a3.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a3.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a3.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a3.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a3.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a3.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[a3.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[a3.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[a3.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[a3.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[a3.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[a3.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[a3.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[a3.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[a3.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[a3.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[a3.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[a3.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[a3.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[a3.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[a3.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[a3.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[a3.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[a3.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[a3.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[a3.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[a3.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[a3.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[a3.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[a3.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[a3.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[a3.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[a3.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[a3.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[a3.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[a3.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[a3.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[a3.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[a3.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[a3.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[a3.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[a3.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[a3.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[a3.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[a3.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[a3.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[a3.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[a3.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[a3.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f11583a = iArr;
        }
    }

    public /* synthetic */ b5(n3 n3Var, g2 g2Var, TextFieldValue textFieldValue, boolean z11, boolean z12, h3 h3Var, i0 i0Var, w6 w6Var, p2 p2Var, c3 c3Var, l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(n3Var, g2Var, textFieldValue, z11, z12, h3Var, i0Var, w6Var, p2Var, c3Var, lVar, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(TextFieldValue textFieldValue) {
        return j0.f45804a;
    }

    private final void l(j jVar) {
        m(u.e(jVar));
    }

    private final void m(List<? extends j> list) {
        m processor = this.state.getProcessor();
        List<? extends j> listN1 = u.n1(list);
        listN1.add(0, new p());
        this.onValueChange.invoke(processor.b(listN1));
    }

    private final void n(l<? super d2, j0> block) {
        d2 d2Var = new d2(this.value, this.offsetMapping, this.state.n(), this.preparedSelectionState);
        block.invoke(d2Var);
        if (z3.g(d2Var.getSelection(), this.value.getSelection()) && s.e(d2Var.getAnnotatedString(), this.value.getText())) {
            return;
        }
        this.onValueChange.invoke(d2Var.a0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(a3 a3Var, b5 b5Var, kotlin.jvm.internal.j0 j0Var, d2 d2Var) {
        TextFieldValue textFieldValueG;
        TextFieldValue textFieldValueC;
        switch (a.f11583a[a3Var.ordinal()]) {
            case 1:
                b5Var.selectionManager.C(false);
                return j0.f45804a;
            case 2:
                b5Var.selectionManager.w0();
                return j0.f45804a;
            case 3:
                b5Var.selectionManager.I();
                return j0.f45804a;
            case 4:
                d2Var.b(new l() { // from class: c3.t4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.q((d2) obj);
                    }
                });
                return j0.f45804a;
            case 5:
                d2Var.c(new l() { // from class: c3.u4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.r((d2) obj);
                    }
                });
                return j0.f45804a;
            case 6:
                d2Var.C();
                return j0.f45804a;
            case 7:
                d2Var.K();
                return j0.f45804a;
            case 8:
                d2Var.H();
                return j0.f45804a;
            case 9:
                d2Var.E();
                return j0.f45804a;
            case 10:
                d2Var.R();
                return j0.f45804a;
            case 11:
                d2Var.A();
                return j0.f45804a;
            case 12:
                d2Var.d0();
                return j0.f45804a;
            case 13:
                d2Var.c0();
                return j0.f45804a;
            case 14:
                d2Var.Q();
                return j0.f45804a;
            case 15:
                d2Var.N();
                return j0.f45804a;
            case 16:
                d2Var.O();
                return j0.f45804a;
            case 17:
                d2Var.P();
                return j0.f45804a;
            case 18:
                d2Var.M();
                return j0.f45804a;
            case 19:
                d2Var.L();
                return j0.f45804a;
            case 20:
                List<j> listZ = d2Var.Z(new l() { // from class: c3.v4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.s((d2) obj);
                    }
                });
                if (listZ != null) {
                    b5Var.m(listZ);
                    j0 j0Var2 = j0.f45804a;
                }
                return j0.f45804a;
            case 21:
                List<j> listZ2 = d2Var.Z(new l() { // from class: c3.w4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.t((d2) obj);
                    }
                });
                if (listZ2 != null) {
                    b5Var.m(listZ2);
                    j0 j0Var3 = j0.f45804a;
                }
                return j0.f45804a;
            case 22:
                List<j> listZ3 = d2Var.Z(new l() { // from class: c3.x4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.u((d2) obj);
                    }
                });
                if (listZ3 != null) {
                    b5Var.m(listZ3);
                    j0 j0Var4 = j0.f45804a;
                }
                return j0.f45804a;
            case 23:
                List<j> listZ4 = d2Var.Z(new l() { // from class: c3.y4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.v((d2) obj);
                    }
                });
                if (listZ4 != null) {
                    b5Var.m(listZ4);
                    j0 j0Var5 = j0.f45804a;
                }
                return j0.f45804a;
            case 24:
                List<j> listZ5 = d2Var.Z(new l() { // from class: c3.z4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.w((d2) obj);
                    }
                });
                if (listZ5 != null) {
                    b5Var.m(listZ5);
                    j0 j0Var6 = j0.f45804a;
                }
                return j0.f45804a;
            case 25:
                List<j> listZ6 = d2Var.Z(new l() { // from class: c3.a5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b5.x((d2) obj);
                    }
                });
                if (listZ6 != null) {
                    b5Var.m(listZ6);
                    j0 j0Var7 = j0.f45804a;
                }
                return j0.f45804a;
            case 26:
                if (b5Var.singleLine) {
                    j0Var.f45117a = b5Var.state.q().invoke(t.j(b5Var.imeAction)).booleanValue();
                } else {
                    b5Var.l(new CommitTextCommand("\n", 1));
                }
                j0 j0Var8 = j0.f45804a;
                return j0.f45804a;
            case 27:
                if (b5Var.singleLine) {
                    j0Var.f45117a = false;
                } else {
                    b5Var.l(new CommitTextCommand("\t", 1));
                }
                j0 j0Var9 = j0.f45804a;
                return j0.f45804a;
            case 28:
                d2Var.S();
                return j0.f45804a;
            case 29:
                d2Var.B().T();
                return j0.f45804a;
            case 30:
                d2Var.J().T();
                return j0.f45804a;
            case 31:
                d2Var.C().T();
                return j0.f45804a;
            case 32:
                d2Var.K().T();
                return j0.f45804a;
            case 33:
                d2Var.H().T();
                return j0.f45804a;
            case 34:
                d2Var.E().T();
                return j0.f45804a;
            case 35:
                d2Var.Q().T();
                return j0.f45804a;
            case 36:
                d2Var.N().T();
                return j0.f45804a;
            case 37:
                d2Var.O().T();
                return j0.f45804a;
            case 38:
                d2Var.P().T();
                return j0.f45804a;
            case 39:
                d2Var.R().T();
                return j0.f45804a;
            case 40:
                d2Var.A().T();
                return j0.f45804a;
            case 41:
                d2Var.d0().T();
                return j0.f45804a;
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                d2Var.c0().T();
                return j0.f45804a;
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 43 */:
                d2Var.M().T();
                return j0.f45804a;
            case 44:
                d2Var.L().T();
                return j0.f45804a;
            case 45:
                d2Var.d();
                return j0.f45804a;
            case 46:
                w6 w6Var = b5Var.undoManager;
                if (w6Var != null) {
                    w6Var.b(d2Var.a0());
                }
                w6 w6Var2 = b5Var.undoManager;
                if (w6Var2 != null && (textFieldValueG = w6Var2.g()) != null) {
                    b5Var.onValueChange.invoke(textFieldValueG);
                    j0 j0Var10 = j0.f45804a;
                }
                return j0.f45804a;
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                w6 w6Var3 = b5Var.undoManager;
                if (w6Var3 != null && (textFieldValueC = w6Var3.c()) != null) {
                    b5Var.onValueChange.invoke(textFieldValueC);
                    j0 j0Var11 = j0.f45804a;
                }
                return j0.f45804a;
            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                b3.b();
            case 49:
                j0 j0Var12 = j0.f45804a;
                return j0.f45804a;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(d2 d2Var) {
        d2Var.B();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(d2 d2Var) {
        d2Var.J();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j s(d2 d2Var) {
        int iR = d2Var.r();
        if (iR == -1) {
            return null;
        }
        return new DeleteSurroundingTextCommand(z3.i(d2Var.getSelection()) - iR, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j t(d2 d2Var) {
        int iL = d2Var.l();
        if (iL != -1) {
            return new DeleteSurroundingTextCommand(0, iL - z3.i(d2Var.getSelection()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j u(d2 d2Var) {
        Integer numU = d2Var.u();
        if (numU == null) {
            return null;
        }
        return new DeleteSurroundingTextCommand(z3.i(d2Var.getSelection()) - numU.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j v(d2 d2Var) {
        Integer numM = d2Var.m();
        if (numM != null) {
            return new DeleteSurroundingTextCommand(0, numM.intValue() - z3.i(d2Var.getSelection()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j w(d2 d2Var) {
        Integer numI = d2Var.i();
        if (numI == null) {
            return null;
        }
        return new DeleteSurroundingTextCommand(z3.i(d2Var.getSelection()) - numI.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j x(d2 d2Var) {
        Integer numF = d2Var.f();
        if (numF != null) {
            return new DeleteSurroundingTextCommand(0, numF.intValue() - z3.i(d2Var.getSelection()));
        }
        return null;
    }

    private final CommitTextCommand y(KeyEvent event) {
        Integer numA;
        if (e5.a(event) && (numA = this.keyCombiner.a(event)) != null) {
            return new CommitTextCommand(z3.a(new StringBuilder(), numA.intValue()).toString(), 1);
        }
        return null;
    }

    public final boolean o(KeyEvent event) {
        final a3 a3VarA;
        CommitTextCommand commitTextCommandY = y(event);
        if (commitTextCommandY != null) {
            if (!this.editable) {
                return false;
            }
            l(commitTextCommandY);
            this.preparedSelectionState.b();
            return true;
        }
        if (!c.e(d.b(event), c.INSTANCE.a()) || (a3VarA = this.keyMapping.a(event)) == null || (a3VarA.getEditsText() && !this.editable)) {
            return false;
        }
        final kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        j0Var.f45117a = true;
        n(new l() { // from class: c3.r4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return b5.p(a3VarA, this, j0Var, (d2) obj);
            }
        });
        w6 w6Var = this.undoManager;
        if (w6Var != null) {
            w6Var.a();
        }
        return j0Var.f45117a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b5(n3 n3Var, g2 g2Var, TextFieldValue textFieldValue, boolean z11, boolean z12, h3 h3Var, i0 i0Var, w6 w6Var, p2 p2Var, c3 c3Var, l<? super TextFieldValue, j0> lVar, int i11) {
        this.state = n3Var;
        this.selectionManager = g2Var;
        this.value = textFieldValue;
        this.editable = z11;
        this.singleLine = z12;
        this.preparedSelectionState = h3Var;
        this.offsetMapping = i0Var;
        this.undoManager = w6Var;
        this.keyCombiner = p2Var;
        this.keyMapping = c3Var;
        this.onValueChange = lVar;
        this.imeAction = i11;
    }

    public /* synthetic */ b5(n3 n3Var, g2 g2Var, TextFieldValue textFieldValue, boolean z11, boolean z12, h3 h3Var, i0 i0Var, w6 w6Var, p2 p2Var, c3 c3Var, l lVar, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(n3Var, g2Var, (i12 & 4) != 0 ? new TextFieldValue((String) null, 0L, (z3) null, 7, (DefaultConstructorMarker) null) : textFieldValue, (i12 & 8) != 0 ? true : z11, (i12 & 16) != 0 ? false : z12, h3Var, (i12 & 64) != 0 ? i0.INSTANCE.a() : i0Var, (i12 & 128) != 0 ? null : w6Var, p2Var, (i12 & 512) != 0 ? e3.a() : c3Var, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? new l() { // from class: c3.s4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return b5.k((TextFieldValue) obj);
            }
        } : lVar, i11, null);
    }
}
