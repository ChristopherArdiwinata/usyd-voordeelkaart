package com.ovolab.asw.consumer2.network.extension.product;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.catalog.Category;
import com.ovolab.asw.consumer2.network.model.product.BaseOption;
import com.ovolab.asw.consumer2.network.model.product.ExtendedAttribute;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductInformation;
import com.ovolab.asw.consumer2.network.model.product.ProductInformationEntry;
import com.ovolab.asw.consumer2.network.model.product.ProductInformationKeys;
import com.ovolab.asw.consumer2.network.model.product.StockLevelStatus;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.product.VariantCategory;
import com.ovolab.asw.consumer2.network.model.product.VariantMatrix;
import com.ovolab.asw.consumer2.network.model.product.VariantOption;
import com.ovolab.asw.consumer2.network.model.product.VariantOptionQualifier;
import com.ovolab.asw.consumer2.network.model.product.VariantValueCategory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: ProductExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0002\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0002\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\u0002\u001a\u0016\u0010\f\u001a\u0004\u0018\u00010\b*\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a\f\u0010\u000f\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\u0016\u0010\u0010\u001a\u0004\u0018\u00010\b*\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a\u0016\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a\f\u0010\u0012\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010\u0013\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010\u0014\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010\u0015\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010\u0016\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010\u0017\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0001\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\b*\u00020\u0005\u001a\f\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u0005\u001a\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019*\u00020\u0005\u001a\n\u0010\u001a\u001a\u00020\n*\u00020\u0002\u001a\n\u0010\u001b\u001a\u00020\n*\u00020\u0002\u001a\n\u0010\u001c\u001a\u00020\n*\u00020\u0002\u001a\f\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u0002\u001a\f\u0010\u001f\u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010 \u001a\u0004\u0018\u00010\b*\u00020\u0002\u001a\f\u0010!\u001a\u0004\u0018\u00010\b*\u00020\u0002¨\u0006\""}, d2 = {"getSelectedOrFirstVariantOption", "Lcom/ovolab/asw/consumer2/network/model/product/VariantOption;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProductVariantOption", "getSelectedVariantMatrix", "Lcom/ovolab/asw/consumer2/network/model/product/VariantMatrix;", "getVariantMatrixForCodeOrNull", "code", "", "isOutOfStock", "", "isInStock", "getVariantTypeOrNull", "index", "", "getVariantTypeForCodeOrNull", "getColorVariantHex", "getVariantValueNameOrNull", "getVariantValueNameForCodeOrNull", "getBaseNotes", "getHeartNotes", "getIngredients", "getTopNotes", "getUses", "getVariantImageOrNull", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "hasMasterBrand", "hasMasterBrandCategory", "hasProductCategory", "getSecondaryPromotion", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getUsesExtendedAttribute", "getFormulationExtendedAttribute", "getOtcExtendedAttribute", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductExtKt {
    public static final String getBaseNotes(Product product) {
        List<ProductInformationEntry> entry;
        Object next;
        s.i(product, "<this>");
        ProductInformation productInformation = product.getProductInformation();
        if (productInformation != null && (entry = productInformation.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), ProductInformationKeys.BASE_NOTES.getKey())) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public static final String getColorVariantHex(Product product, int i11) {
        VariantValueCategory variantValueCategory;
        String code;
        List listP0;
        VariantMatrix variantMatrix;
        String colorVariantHex;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix2 = product.getVariantMatrix();
        if (variantMatrix2 != null && (variantMatrix = (VariantMatrix) u.v0(variantMatrix2, i11)) != null && (colorVariantHex = getColorVariantHex(variantMatrix)) != null) {
            return colorVariantHex;
        }
        List<VariantValueCategory> variantValueCategories = product.getVariantValueCategories();
        if (variantValueCategories == null || (variantValueCategory = (VariantValueCategory) u.v0(variantValueCategories, i11)) == null || (code = variantValueCategory.getCode()) == null || (listP0 = r.P0(code, new String[]{","}, false, 0, 6, null)) == null) {
            return null;
        }
        return (String) u.v0(listP0, 0);
    }

    public static /* synthetic */ String getColorVariantHex$default(Product product, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return getColorVariantHex(product, i11);
    }

    public static final String getFormulationExtendedAttribute(Product product) {
        Object next;
        s.i(product, "<this>");
        List<ExtendedAttribute> extendedAttributes = product.getExtendedAttributes();
        if (extendedAttributes != null) {
            Iterator<T> it = extendedAttributes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ExtendedAttribute) next).getCode(), "formulation")) {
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

    public static final String getHeartNotes(Product product) {
        List<ProductInformationEntry> entry;
        Object next;
        s.i(product, "<this>");
        ProductInformation productInformation = product.getProductInformation();
        if (productInformation != null && (entry = productInformation.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), ProductInformationKeys.HEART_NOTES.getKey())) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public static final String getIngredients(Product product) {
        List<ProductInformationEntry> entry;
        Object next;
        s.i(product, "<this>");
        ProductInformation productInformation = product.getProductInformation();
        if (productInformation != null && (entry = productInformation.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), ProductInformationKeys.INGREDIENTS.getKey())) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public static final String getOtcExtendedAttribute(Product product) {
        Object next;
        s.i(product, "<this>");
        List<ExtendedAttribute> extendedAttributes = product.getExtendedAttributes();
        if (extendedAttributes != null) {
            Iterator<T> it = extendedAttributes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ExtendedAttribute) next).getCode(), "otcProductIndicator")) {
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

    public static final VariantOption getProductVariantOption(Product product) {
        Object next;
        BaseOption baseOption;
        List<VariantOption> options;
        Object next2;
        s.i(product, "<this>");
        List<BaseOption> baseOptions = product.getBaseOptions();
        if (baseOptions != null && (baseOption = (BaseOption) u.v0(baseOptions, 0)) != null && (options = baseOption.getOptions()) != null) {
            Iterator<T> it = options.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (s.e(((VariantOption) next2).getCode(), product.getCode())) {
                    break;
                }
            }
            VariantOption variantOption = (VariantOption) next2;
            if (variantOption != null) {
                return variantOption;
            }
        }
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            Iterator<T> it2 = variantMatrix.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                VariantOption variantOption2 = ((VariantMatrix) next).getVariantOption();
                if (s.e(variantOption2 != null ? variantOption2.getCode() : null, product.getCode())) {
                    break;
                }
            }
            VariantMatrix variantMatrix2 = (VariantMatrix) next;
            if (variantMatrix2 != null) {
                return variantMatrix2.getVariantOption();
            }
        }
        return null;
    }

    public static final TopPromotion getSecondaryPromotion(Product product) {
        s.i(product, "<this>");
        List<TopPromotion> promotions = product.getPromotions();
        if (promotions != null) {
            return (TopPromotion) u.u0(promotions);
        }
        return null;
    }

    public static final VariantOption getSelectedOrFirstVariantOption(Product product) {
        BaseOption baseOption;
        List<VariantOption> options;
        BaseOption baseOption2;
        VariantOption selected;
        s.i(product, "<this>");
        List<BaseOption> baseOptions = product.getBaseOptions();
        if (baseOptions != null && (baseOption2 = (BaseOption) u.v0(baseOptions, 0)) != null && (selected = baseOption2.getSelected()) != null) {
            return selected;
        }
        List<BaseOption> baseOptions2 = product.getBaseOptions();
        if (baseOptions2 == null || (baseOption = (BaseOption) u.v0(baseOptions2, 0)) == null || (options = baseOption.getOptions()) == null) {
            return null;
        }
        return (VariantOption) u.v0(options, 0);
    }

    public static final VariantMatrix getSelectedVariantMatrix(Product product) {
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        Object obj = null;
        if (variantMatrix == null) {
            return null;
        }
        Iterator<T> it = variantMatrix.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            VariantOption variantOption = ((VariantMatrix) next).getVariantOption();
            String code = variantOption != null ? variantOption.getCode() : null;
            VariantOption selectedOrFirstVariantOption = getSelectedOrFirstVariantOption(product);
            if (s.e(code, selectedOrFirstVariantOption != null ? selectedOrFirstVariantOption.getCode() : null)) {
                obj = next;
                break;
            }
        }
        return (VariantMatrix) obj;
    }

    public static final String getTopNotes(Product product) {
        List<ProductInformationEntry> entry;
        Object next;
        s.i(product, "<this>");
        ProductInformation productInformation = product.getProductInformation();
        if (productInformation != null && (entry = productInformation.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), ProductInformationKeys.TOP_NOTES.getKey())) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public static final String getUses(Product product) {
        List<ProductInformationEntry> entry;
        Object next;
        s.i(product, "<this>");
        ProductInformation productInformation = product.getProductInformation();
        if (productInformation != null && (entry = productInformation.getEntry()) != null) {
            Iterator<T> it = entry.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ProductInformationEntry) next).getKey(), ProductInformationKeys.IGC_USES.getKey())) {
                    break;
                }
            }
            ProductInformationEntry productInformationEntry = (ProductInformationEntry) next;
            if (productInformationEntry != null) {
                return productInformationEntry.getValue();
            }
        }
        return null;
    }

    public static final String getUsesExtendedAttribute(Product product) {
        Object next;
        s.i(product, "<this>");
        List<ExtendedAttribute> extendedAttributes = product.getExtendedAttributes();
        if (extendedAttributes != null) {
            Iterator<T> it = extendedAttributes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((ExtendedAttribute) next).getCode(), "uses")) {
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

    public static final ImageResource getVariantImageOrNull(VariantMatrix variantMatrix) {
        List<VariantOptionQualifier> variantOptionQualifiers;
        VariantOptionQualifier variantOptionQualifier;
        s.i(variantMatrix, "<this>");
        VariantOption variantOption = variantMatrix.getVariantOption();
        if (variantOption == null || (variantOptionQualifiers = variantOption.getVariantOptionQualifiers()) == null || (variantOptionQualifier = (VariantOptionQualifier) u.v0(variantOptionQualifiers, 0)) == null) {
            return null;
        }
        return variantOptionQualifier.getImage();
    }

    public static final VariantMatrix getVariantMatrixForCodeOrNull(Product product, String str) {
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        Object obj = null;
        if (variantMatrix == null) {
            return null;
        }
        Iterator<T> it = variantMatrix.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            VariantOption variantOption = ((VariantMatrix) next).getVariantOption();
            if (s.e(variantOption != null ? variantOption.getCode() : null, str)) {
                obj = next;
                break;
            }
        }
        return (VariantMatrix) obj;
    }

    public static final String getVariantTypeForCodeOrNull(Product product) {
        Object next;
        VariantCategory parentVariantCategory;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            Iterator<T> it = variantMatrix.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                VariantOption variantOption = ((VariantMatrix) next).getVariantOption();
                if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                    break;
                }
            }
            VariantMatrix variantMatrix2 = (VariantMatrix) next;
            if (variantMatrix2 != null && (parentVariantCategory = variantMatrix2.getParentVariantCategory()) != null) {
                return parentVariantCategory.getName();
            }
        }
        return null;
    }

    public static final String getVariantTypeOrNull(Product product, int i11) {
        VariantValueCategory variantValueCategory;
        List<VariantCategory> superCategories;
        VariantCategory variantCategory;
        VariantMatrix variantMatrix;
        VariantCategory parentVariantCategory;
        String name;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix2 = product.getVariantMatrix();
        if (variantMatrix2 != null && (variantMatrix = (VariantMatrix) u.v0(variantMatrix2, i11)) != null && (parentVariantCategory = variantMatrix.getParentVariantCategory()) != null && (name = parentVariantCategory.getName()) != null) {
            return name;
        }
        List<VariantValueCategory> variantValueCategories = product.getVariantValueCategories();
        if (variantValueCategories == null || (variantValueCategory = (VariantValueCategory) u.v0(variantValueCategories, i11)) == null || (superCategories = variantValueCategory.getSuperCategories()) == null || (variantCategory = (VariantCategory) u.v0(superCategories, i11)) == null) {
            return null;
        }
        return variantCategory.getName();
    }

    public static /* synthetic */ String getVariantTypeOrNull$default(Product product, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return getVariantTypeOrNull(product, i11);
    }

    public static final String getVariantValueNameForCodeOrNull(Product product) {
        VariantValueCategory variantValueCategory;
        Object next;
        String variantValueNameOrNull;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix = product.getVariantMatrix();
        if (variantMatrix != null) {
            Iterator<T> it = variantMatrix.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                VariantOption variantOption = ((VariantMatrix) next).getVariantOption();
                if (s.e(variantOption != null ? variantOption.getCode() : null, product.getCode())) {
                    break;
                }
            }
            VariantMatrix variantMatrix2 = (VariantMatrix) next;
            if (variantMatrix2 != null && (variantValueNameOrNull = getVariantValueNameOrNull(variantMatrix2)) != null) {
                return variantValueNameOrNull;
            }
        }
        List<VariantValueCategory> variantValueCategories = product.getVariantValueCategories();
        if (variantValueCategories == null || (variantValueCategory = (VariantValueCategory) u.u0(variantValueCategories)) == null) {
            return null;
        }
        return variantValueCategory.getName();
    }

    public static final String getVariantValueNameOrNull(Product product, int i11) {
        VariantValueCategory variantValueCategory;
        VariantMatrix variantMatrix;
        String variantValueNameOrNull;
        s.i(product, "<this>");
        List<VariantMatrix> variantMatrix2 = product.getVariantMatrix();
        if (variantMatrix2 != null && (variantMatrix = (VariantMatrix) u.v0(variantMatrix2, i11)) != null && (variantValueNameOrNull = getVariantValueNameOrNull(variantMatrix)) != null) {
            return variantValueNameOrNull;
        }
        List<VariantValueCategory> variantValueCategories = product.getVariantValueCategories();
        if (variantValueCategories == null || (variantValueCategory = (VariantValueCategory) u.v0(variantValueCategories, i11)) == null) {
            return null;
        }
        return variantValueCategory.getName();
    }

    public static /* synthetic */ String getVariantValueNameOrNull$default(Product product, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return getVariantValueNameOrNull(product, i11);
    }

    public static final boolean hasMasterBrand(Product product) {
        s.i(product, "<this>");
        MasterBrand masterBrand = product.getMasterBrand();
        String brandUrl = masterBrand != null ? masterBrand.getBrandUrl() : null;
        if (brandUrl == null || r.q0(brandUrl)) {
            return false;
        }
        MasterBrand masterBrand2 = product.getMasterBrand();
        String name = masterBrand2 != null ? masterBrand2.getName() : null;
        return (name == null || r.q0(name)) ? false : true;
    }

    public static final boolean hasMasterBrandCategory(Product product) {
        s.i(product, "<this>");
        MasterBrand masterBrand = product.getMasterBrand();
        Category category = masterBrand != null ? masterBrand.getCategory() : null;
        String url = category != null ? category.getUrl() : null;
        if (url == null || r.q0(url)) {
            return false;
        }
        String name = category != null ? category.getName() : null;
        return (name == null || r.q0(name)) ? false : true;
    }

    public static final boolean hasProductCategory(Product product) {
        s.i(product, "<this>");
        Category productCategory = product.getProductCategory();
        String url = productCategory != null ? productCategory.getUrl() : null;
        if (url == null || r.q0(url)) {
            return false;
        }
        Category productCategory2 = product.getProductCategory();
        String name = productCategory2 != null ? productCategory2.getName() : null;
        return (name == null || r.q0(name)) ? false : true;
    }

    public static final boolean isInStock(Product product) {
        s.i(product, "<this>");
        return !isOutOfStock(product);
    }

    public static final boolean isOutOfStock(Product product) {
        s.i(product, "<this>");
        if (product.getStock() == null || product.getStock().getStockLevelStatus() == StockLevelStatus.OUT_OF_STOCK) {
            return true;
        }
        Long stockLevel = product.getStock().getStockLevel();
        return stockLevel != null && stockLevel.longValue() == 0;
    }

    public static final String getColorVariantHex(VariantMatrix variantMatrix) {
        String code;
        List listP0;
        s.i(variantMatrix, "<this>");
        VariantValueCategory variantValueCategory = variantMatrix.getVariantValueCategory();
        if (variantValueCategory == null || (code = variantValueCategory.getCode()) == null || (listP0 = r.P0(code, new String[]{","}, false, 0, 6, null)) == null) {
            return null;
        }
        return (String) u.v0(listP0, 0);
    }

    public static final String getVariantValueNameOrNull(VariantMatrix variantMatrix) {
        s.i(variantMatrix, "<this>");
        VariantValueCategory variantValueCategory = variantMatrix.getVariantValueCategory();
        if (variantValueCategory != null) {
            return variantValueCategory.getName();
        }
        return null;
    }

    public static final boolean isOutOfStock(VariantOption variantOption) {
        s.i(variantOption, "<this>");
        if (variantOption.getStock() == null || variantOption.getStock().getStockLevelStatus() == StockLevelStatus.OUT_OF_STOCK) {
            return true;
        }
        Long stockLevel = variantOption.getStock().getStockLevel();
        return stockLevel != null && stockLevel.longValue() == 0;
    }
}
