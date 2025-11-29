package org.example.productservice.Client;

import org.example.productservice.DTOs.FakeStoreProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.lang.reflect.Type;
import java.util.List;

@Component
public class FakeStoreAPIClient {

    @Autowired
    private RestTemplate restTemplate;

    public FakeStoreProductDTO getProductById(Long id) {
        ResponseEntity<FakeStoreProductDTO> responseEntity =
                requestForEntity(
                        HttpMethod.GET,
                        "http://fakestoreapi.com/products/{id}",
                        null,
                        FakeStoreProductDTO.class,
                        id);
        if(validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }

        return null;
    }

    public FakeStoreProductDTO addProduct(FakeStoreProductDTO fakeStoreProductDTO) {
        ResponseEntity<FakeStoreProductDTO> responseEntity =
                requestForEntity(
                        HttpMethod.POST,
                        "https://fakestoreapi.com/products",
                        fakeStoreProductDTO,
                        FakeStoreProductDTO.class
                );

        if(validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }
        return null;
    }

    public FakeStoreProductDTO updateProduct(Long id,FakeStoreProductDTO fakeStoreProductDtoInput) {
        ResponseEntity<FakeStoreProductDTO> responseEntity =
                requestForEntity(
                        HttpMethod.PUT,
                        "https://fakestoreapi.com/products/{id}",
                        fakeStoreProductDtoInput,
                        FakeStoreProductDTO.class,
                        id
                );

        FakeStoreProductDTO fakeStoreProductDTO= responseEntity.getBody();

        if(validateResponse(responseEntity)) {
            return fakeStoreProductDTO;
        }

        return null;
    }

    public List<FakeStoreProductDTO> getProducts() {

        ResponseEntity<List<FakeStoreProductDTO>> responseEntity =
                requestForEntity(
                        HttpMethod.GET,
                        "https://fakestoreapi.com/products",
                        null,
                        new ParameterizedTypeReference<List<FakeStoreProductDTO>>() {}
                );

        if (validateResponse(responseEntity)){
            return responseEntity.getBody();
        }

        return null;
    }

    public FakeStoreProductDTO deleteProduct(Long id) {

        ResponseEntity<FakeStoreProductDTO> responseEntity =
                requestForEntity(
                        HttpMethod.DELETE,
                        "https://fakestoreapi.com/products/{id}",
                        null,
                        FakeStoreProductDTO.class,
                        id
                );

        if (validateResponse(responseEntity)) {
            return responseEntity.getBody();
        }

        return null;

    }

    private <T> Boolean validateResponse(ResponseEntity<T> responseEntity) {
        if(responseEntity != null &&
                responseEntity.getBody() != null &&
                responseEntity.getStatusCode().is2xxSuccessful()) {
            return true;
        }

        return false;
    }

    private <T> ResponseEntity<T> requestForEntity(
            HttpMethod httpMethod,
            String url,
            @Nullable Object request,
            Class<T> responseType,
            Object... uriVariables)
            throws RestClientException
    {
        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
        ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
        return restTemplate.execute(
                url,
                httpMethod,
                requestCallback,
                responseExtractor,
                uriVariables);
    }

    private <T> ResponseEntity<T> requestForEntity(
            HttpMethod httpMethod,
            String url,
            @Nullable Object request,
            ParameterizedTypeReference<T> responseType,
            Object... uriVariables)
            throws RestClientException
    {
        return restTemplate.exchange(
                url,
                httpMethod,
                request == null ? HttpEntity.EMPTY : new HttpEntity<>(request),
                responseType,
                uriVariables
        );
    }
}
