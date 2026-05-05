package b6;

import b6.i;
import b6.x;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Lb6/l;", "Lb6/y0;", "typefaceRequest", "Lb6/i;", "asyncTypefaceCache", "Lb6/l0;", "platformFontLoader", "Lkotlin/Function1;", "", "createDefaultTypeface", "Ll30/s;", "b", "(Ljava/util/List;Lb6/y0;Lb6/i;Lb6/l0;Lz30/l;)Ll30/s;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final l30.s<List<l>, Object> b(List<? extends l> list, TypefaceRequest typefaceRequest, i iVar, l0 l0Var, z30.l<? super TypefaceRequest, ? extends Object> lVar) {
        Object objInvoke;
        Object objInvoke2;
        Object objB;
        Object result;
        int size = list.size();
        List listT = null;
        for (int i11 = 0; i11 < size; i11++) {
            l lVar2 = list.get(i11);
            int loadingStrategy = lVar2.getLoadingStrategy();
            x.Companion companion = x.INSTANCE;
            if (x.e(loadingStrategy, companion.b())) {
                synchronized (iVar.cacheLock) {
                    try {
                        i.Key key = new i.Key(lVar2, l0Var.getCacheKey());
                        i.a aVar = (i.a) iVar.resultCache.d(key);
                        if (aVar == null) {
                            aVar = (i.a) iVar.permanentCache.e(key);
                        }
                        if (aVar != null) {
                            objInvoke2 = aVar.getResult();
                        } else {
                            l30.j0 j0Var = l30.j0.f45804a;
                            try {
                                objInvoke = l0Var.a(lVar2);
                            } catch (Exception unused) {
                                objInvoke = lVar.invoke(typefaceRequest);
                            }
                            Object obj = objInvoke;
                            i.f(iVar, lVar2, l0Var, obj, false, 8, null);
                            objInvoke2 = obj;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (objInvoke2 == null) {
                    objInvoke2 = lVar.invoke(typefaceRequest);
                }
                return l30.z.a(listT, b0.a(typefaceRequest.getFontSynthesis(), objInvoke2, lVar2, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
            }
            if (x.e(loadingStrategy, companion.c())) {
                synchronized (iVar.cacheLock) {
                    try {
                        i.Key key2 = new i.Key(lVar2, l0Var.getCacheKey());
                        i.a aVar2 = (i.a) iVar.resultCache.d(key2);
                        if (aVar2 == null) {
                            aVar2 = (i.a) iVar.permanentCache.e(key2);
                        }
                        if (aVar2 != null) {
                            result = aVar2.getResult();
                        } else {
                            l30.j0 j0Var2 = l30.j0.f45804a;
                            try {
                                u.Companion companion2 = l30.u.INSTANCE;
                                objB = l30.u.b(l0Var.a(lVar2));
                            } catch (Throwable th3) {
                                u.Companion companion3 = l30.u.INSTANCE;
                                objB = l30.u.b(l30.v.a(th3));
                            }
                            Object obj2 = l30.u.g(objB) ? null : objB;
                            i.f(iVar, lVar2, l0Var, obj2, false, 8, null);
                            result = obj2;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (result != null) {
                    return l30.z.a(listT, b0.a(typefaceRequest.getFontSynthesis(), result, lVar2, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
            } else {
                if (!x.e(loadingStrategy, companion.a())) {
                    throw new IllegalStateException("Unknown font type " + lVar2);
                }
                i.a aVarD = iVar.d(lVar2, l0Var);
                if (aVarD != null) {
                    if (!i.a.e(aVarD.getResult()) && aVarD.getResult() != null) {
                        return l30.z.a(listT, b0.a(typefaceRequest.getFontSynthesis(), aVarD.getResult(), lVar2, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                    }
                } else if (listT == null) {
                    listT = kotlin.collections.u.t(lVar2);
                } else {
                    listT.add(lVar2);
                }
            }
        }
        return l30.z.a(listT, lVar.invoke(typefaceRequest));
    }
}
