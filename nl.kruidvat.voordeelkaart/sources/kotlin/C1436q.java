package kotlin;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.product.ExtendedAttribute;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductInformation;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.product.VariantCategory;
import com.ovolab.asw.consumer2.network.model.product.VariantMatrix;
import com.ovolab.asw.consumer2.network.model.product.VariantOption;
import com.ovolab.asw.consumer2.network.model.product.VariantValueCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;
import yi0.a;

/* JADX INFO: renamed from: ca0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProductDetailsExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u0005*\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0015\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0002*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0015\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001e\u0010\u0015\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001f\u0010\u0015\u001a'\u0010!\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020 \u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b!\u0010\u0004\u001a\u0015\u0010\"\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\"\u0010\u0015\u001a\u0013\u0010#\u001a\u00020\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b%\u0010$\u001a\u0013\u0010&\u001a\u00020\u0005*\u0004\u0018\u00010\u0000¢\u0006\u0004\b&\u0010$\u001a\u0013\u0010(\u001a\u0004\u0018\u00010'*\u00020\u0000¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "", "c", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ljava/util/List;", "", "hasColorVariants", "h", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Z)Ljava/util/List;", "", "listProductsCodes", "Lcom/ovolab/asw/consumer2/network/model/product/VariantMatrix;", "rootVm", "Lca0/s;", "variantType", "a", "(Ljava/util/List;Ljava/util/List;Lca0/s;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;", "s", "(Lcom/ovolab/asw/consumer2/network/model/product/VariantCategory;Lca0/s;)Z", "k", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Ljava/lang/String;", "j", "n", "m", "l", "o", "Lcom/ovolab/asw/consumer2/network/model/product/ExtendedAttribute;", "b", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lcom/ovolab/asw/consumer2/network/model/product/ExtendedAttribute;", "e", "i", "Ll30/s;", "d", "f", "q", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Z", "p", "r", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "g", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1436q {
    private static final List<String> a(List<String> list, List<VariantMatrix> list2, EnumC1438s enumC1438s) {
        String code;
        VariantCategory parentVariantCategory;
        if (list2 != null) {
            for (VariantMatrix variantMatrix : list2) {
                VariantOption variantOption = variantMatrix.getVariantOption();
                if (variantOption != null && (code = variantOption.getCode()) != null && (enumC1438s == null || ((parentVariantCategory = variantMatrix.getParentVariantCategory()) != null && s(parentVariantCategory, enumC1438s)))) {
                    list.add(code);
                }
                a(list, variantMatrix.getElements(), enumC1438s);
            }
        }
        return list;
    }

    public static final ExtendedAttribute b(Product product) {
        List<ExtendedAttribute> extendedAttributes;
        Object obj = null;
        if (product == null || (extendedAttributes = product.getExtendedAttributes()) == null) {
            return null;
        }
        Iterator<T> it = extendedAttributes.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (s.e(((ExtendedAttribute) next).getCode(), "promoAssortment")) {
                obj = next;
                break;
            }
        }
        return (ExtendedAttribute) obj;
    }

    public static final List<String> c(Product product) {
        return product == null ? u.n() : a(new ArrayList(), product.getVariantMatrix(), EnumC1438s.Color);
    }

    public static final List<l30.s<String, String>> d(Product product) {
        ArrayList arrayList;
        List<ExtendedAttribute> extendedAttributes;
        if (product == null || (extendedAttributes = product.getExtendedAttributes()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : extendedAttributes) {
                String code = ((ExtendedAttribute) obj).getCode();
                if (code != null && r.T(code, "legalInfo", true)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String value = ((ExtendedAttribute) it.next()).getValue();
            List listP0 = value != null ? r.P0(value, new String[]{"|"}, false, 0, 6, null) : null;
            String str = listP0 != null ? (String) u.v0(listP0, 0) : null;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = listP0 != null ? (String) u.v0(listP0, 1) : null;
            if (str3 != null) {
                str2 = str3;
            }
            arrayList2.add(new l30.s(str, str2));
        }
        return arrayList2;
    }

    public static final String e(Product product) {
        List<ExtendedAttribute> extendedAttributes;
        Object next;
        String value;
        if (product != null && (extendedAttributes = product.getExtendedAttributes()) != null) {
            Iterator<T> it = extendedAttributes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ExtendedAttribute) next).getCode(), "informativeText3")) {
                    break;
                }
            }
            ExtendedAttribute extendedAttribute = (ExtendedAttribute) next;
            if (extendedAttribute != null && (value = extendedAttribute.getValue()) != null) {
                if (r.q0(value)) {
                    value = null;
                }
                if (value != null) {
                    return a.c(value).w1();
                }
            }
        }
        return null;
    }

    public static final String f(Product product) {
        ProductInformation productInformation;
        if (product == null || (productInformation = product.getProductInformation()) == null) {
            return null;
        }
        return productInformation.get("informativeText3");
    }

    public static final TopPromotion g(Product product) {
        s.i(product, "<this>");
        List<TopPromotion> promotions = product.getPromotions();
        if (promotions != null) {
            return (TopPromotion) u.u0(promotions);
        }
        return null;
    }

    public static final List<String> h(Product product, boolean z11) {
        if (product == null) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        if (!z11) {
            return a(arrayList, product.getVariantMatrix(), EnumC1438s.Size);
        }
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        ArrayList arrayList2 = null;
        if (variantMatrix != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : variantMatrix) {
                VariantOption variantOption = ((VariantMatrix) obj).getVariantOption();
                if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                    arrayList3.add(obj);
                }
            }
            arrayList2 = arrayList3;
        }
        return a(arrayList, arrayList2, EnumC1438s.Size);
    }

    public static final String i(Product product) {
        List<ExtendedAttribute> extendedAttributes;
        Object next;
        if (product != null && (extendedAttributes = product.getExtendedAttributes()) != null) {
            Iterator<T> it = extendedAttributes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ExtendedAttribute) next).getCode(), "targetConsumerAge")) {
                    break;
                }
            }
            ExtendedAttribute extendedAttribute = (ExtendedAttribute) next;
            if (extendedAttribute != null) {
                return extendedAttribute.getValue();
            }
        }
        return null;
    }

    public static final String j(Product product) {
        List<Category> categories;
        Object next;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            for (VariantMatrix variantMatrix2 : variantMatrix) {
                if (s(variantMatrix2.getParentVariantCategory(), EnumC1438s.Color)) {
                    VariantOption variantOption = variantMatrix2.getVariantOption();
                    if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                        VariantValueCategory variantValueCategory = variantMatrix2.getVariantValueCategory();
                        if (variantValueCategory != null) {
                            return variantValueCategory.getCode();
                        }
                        return null;
                    }
                }
            }
        }
        List<VariantMatrix> variantMatrix3 = product.getVariantMatrix();
        if (variantMatrix3 != null && !variantMatrix3.isEmpty() && (categories = product.getCategories()) != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((Category) next).getCode(), "color")) {
                    break;
                }
            }
            Category category = (Category) next;
            if (category != null) {
                return category.getName();
            }
        }
        return null;
    }

    public static final String k(Product product) {
        List<Category> categories;
        Object next;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            for (VariantMatrix variantMatrix2 : variantMatrix) {
                if (s(variantMatrix2.getParentVariantCategory(), EnumC1438s.Color)) {
                    VariantOption variantOption = variantMatrix2.getVariantOption();
                    if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                        VariantValueCategory variantValueCategory = variantMatrix2.getVariantValueCategory();
                        if (variantValueCategory != null) {
                            return variantValueCategory.getName();
                        }
                        return null;
                    }
                }
            }
        }
        List<VariantMatrix> variantMatrix3 = product.getVariantMatrix();
        if (variantMatrix3 != null && !variantMatrix3.isEmpty() && (categories = product.getCategories()) != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((Category) next).getCode(), "color")) {
                    break;
                }
            }
            Category category = (Category) next;
            if (category != null) {
                return category.getName();
            }
        }
        return null;
    }

    public static final String l(Product product) {
        List<Category> categories;
        Object next;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            for (VariantMatrix variantMatrix2 : variantMatrix) {
                if (s(variantMatrix2.getParentVariantCategory(), EnumC1438s.Size)) {
                    VariantOption variantOption = variantMatrix2.getVariantOption();
                    if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                        VariantValueCategory variantValueCategory = variantMatrix2.getVariantValueCategory();
                        if (variantValueCategory != null) {
                            return variantValueCategory.getName();
                        }
                        return null;
                    }
                }
            }
        }
        List<VariantMatrix> variantMatrix3 = product.getVariantMatrix();
        if (variantMatrix3 != null && !variantMatrix3.isEmpty() && (categories = product.getCategories()) != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((Category) next).getCode(), "size")) {
                    break;
                }
            }
            Category category = (Category) next;
            if (category != null) {
                return category.getName();
            }
        }
        return null;
    }

    public static final String m(Product product) {
        Object next;
        s.i(product, "<this>");
        List<Category> categories = product.getCategories();
        if (categories != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String code = ((Category) next).getCode();
                if (code != null && r.V(code, "#", false, 2, null)) {
                    break;
                }
            }
            Category category = (Category) next;
            if (category != null) {
                return category.getCode();
            }
        }
        return null;
    }

    public static final String n(Product product) {
        Object next;
        s.i(product, "<this>");
        List<Category> categories = product.getCategories();
        if (categories != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String code = ((Category) next).getCode();
                if (code != null && r.V(code, "#", false, 2, null)) {
                    break;
                }
            }
            Category category = (Category) next;
            if (category != null) {
                return category.getName();
            }
        }
        return null;
    }

    public static final String o(Product product) {
        Object next;
        String url;
        String url2;
        s.i(product, "<this>");
        List<Category> categories = product.getCategories();
        if (categories != null) {
            Iterator<T> it = categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Category category = (Category) next;
                String url3 = category.getUrl();
                if ((url3 != null && r.b0(url3, "eu-", false, 2, null)) || (((url = category.getUrl()) != null && r.b0(url, "/size", false, 2, null)) || ((url2 = category.getUrl()) != null && r.b0(url2, "maat", false, 2, null)))) {
                    break;
                }
            }
            Category category2 = (Category) next;
            if (category2 != null) {
                return category2.getName();
            }
        }
        return null;
    }

    public static final boolean p(Product product) {
        ExtendedAttribute extendedAttributeB;
        return s.e((product == null || (extendedAttributeB = b(product)) == null) ? null : extendedAttributeB.getValue(), EnumC1439t.ASSORTMENT.getValue());
    }

    public static final boolean q(Product product) {
        ExtendedAttribute extendedAttributeB;
        return s.e((product == null || (extendedAttributeB = b(product)) == null) ? null : extendedAttributeB.getValue(), EnumC1439t.PROMO.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean r(com.ovolab.asw.consumer2.network.model.product.Product r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.lang.Boolean r1 = r5.getReviewDisabled()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.s.e(r1, r2)
            if (r1 != 0) goto Lc4
            java.lang.Boolean r1 = r5.getPharmacy()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.s.e(r1, r2)
            if (r1 == 0) goto Lc4
            java.lang.Boolean r1 = r5.isLoyaltyProduct()
            boolean r1 = kotlin.jvm.internal.s.e(r1, r2)
            if (r1 == 0) goto Lc4
            java.util.List r1 = r5.getCategories()
            if (r1 == 0) goto Lc4
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L33
            goto L51
        L33:
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            com.ovolab.asw.consumer2.network.model.catalog.Category r2 = (com.ovolab.asw.consumer2.network.model.catalog.Category) r2
            java.lang.Boolean r2 = r2.getReviewDisabled()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.s.e(r2, r3)
            if (r2 == 0) goto L37
            goto Lc4
        L51:
            java.util.List r1 = r5.getCategoriesHierarchy()
            if (r1 == 0) goto Lc4
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L5e
            goto L98
        L5e:
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r1.next()
            com.ovolab.asw.consumer2.network.model.product.ProductCategoriesHierarchy r2 = (com.ovolab.asw.consumer2.network.model.product.ProductCategoriesHierarchy) r2
            java.util.List r2 = r2.getCategories()
            if (r2 == 0) goto Lc4
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L7b
            goto L62
        L7b:
            java.util.Iterator r2 = r2.iterator()
        L7f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L62
            java.lang.Object r3 = r2.next()
            com.ovolab.asw.consumer2.network.model.catalog.Category r3 = (com.ovolab.asw.consumer2.network.model.catalog.Category) r3
            java.lang.Boolean r3 = r3.getReviewDisabled()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.s.e(r3, r4)
            if (r3 == 0) goto L7f
            goto Lc4
        L98:
            java.util.List r5 = r5.getErpCategories()
            if (r5 == 0) goto Lc4
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto La5
            goto Lc2
        La5:
            java.util.Iterator r5 = r5.iterator()
        La9:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lc2
            java.lang.Object r1 = r5.next()
            com.ovolab.asw.consumer2.network.model.catalog.Category r1 = (com.ovolab.asw.consumer2.network.model.catalog.Category) r1
            java.lang.Boolean r1 = r1.getReviewDisabled()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.s.e(r1, r2)
            if (r1 == 0) goto La9
            goto Lc4
        Lc2:
            r5 = 1
            return r5
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1436q.r(com.ovolab.asw.consumer2.network.model.product.Product):boolean");
    }

    public static final boolean s(VariantCategory variantCategory, EnumC1438s variantType) {
        String name;
        List<String> listB;
        s.i(variantType, "variantType");
        if (variantCategory == null || (name = variantCategory.getName()) == null || ((listB = variantType.b()) != null && listB.isEmpty())) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            if (r.Z(name, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }
}
