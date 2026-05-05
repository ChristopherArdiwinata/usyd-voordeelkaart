package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import n5.h1;
import o4.m;

/* JADX INFO: compiled from: FocusPropertiesModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lt4/z;", "Ll30/j0;", "a", "(Lt4/z;)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    public static final void a(z zVar) {
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!zVar.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar = new b4.c(new m.c[16], 0);
        m.c child = zVar.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar, zVar.getNode(), false);
        } else {
            cVar.b(child);
        }
        while (cVar.getSize() != 0) {
            m.c cVarJ = (m.c) cVar.r(cVar.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar2 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                p0.a((o0) cVarJ);
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar2.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar2.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar2);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
    }
}
