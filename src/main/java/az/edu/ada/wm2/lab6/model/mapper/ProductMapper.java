package az.edu.ada.wm2.lab6.model.mapper;

import az.edu.ada.wm2.lab6.model.dto.ProductRequestDto;
import az.edu.ada.wm2.lab6.model.dto.ProductResponseDto;
import az.edu.ada.wm2.lab6.model.entity.Category;
import az.edu.ada.wm2.lab6.model.entity.Product;
import java.util.Set;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categoryNames", source = "categories")
    ProductResponseDto toResponseDto(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categories", ignore = true)
    Product toEntity(ProductRequestDto dto);

    default List<String> mapCategoriesToNames(Set<Category> categories) {
        if (categories == null) return List.of();
        return categories.stream()
            .map(Category::getName)
            .toList();
    }
}