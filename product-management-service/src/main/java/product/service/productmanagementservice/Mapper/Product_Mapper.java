    package product.service.productmanagementservice.Mapper;

    import org.mapstruct.Mapper;
    import product.service.productmanagementservice.Entity.ProductEntity;
    import product.service.productmanagementservice.prodrequest.Product_reques;
    import product.service.productmanagementservice.prodresponse.Product_response;

    @Mapper(componentModel = "spring")
    public interface Product_Mapper {
        ProductEntity toProductEntity(Product_reques product_reques);


        Product_response toProductResponse(ProductEntity productEntity);


    }
