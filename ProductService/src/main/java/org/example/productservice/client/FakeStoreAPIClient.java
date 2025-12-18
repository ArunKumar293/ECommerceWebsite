package org.example.productservice.client;

import org.example.productservice.dto.FakeStoreProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class FakeStoreAPIClient {

    @Autowired
    private RestTemplate restTemplate;

    public FakeStoreProductDTO getProductById(Long id) {

        System.out.println(" Request");

        ResponseEntity<FakeStoreProductDTO> responseEntity =
                requestForEntity(
                        HttpMethod.GET,
                        "http://fakestoreapi.com/products/{id}",
                        null,
                        FakeStoreProductDTO.class,
                        id);

        System.out.println(" Request done");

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
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<?> entity =
                request == null ? new HttpEntity<>(headers)
                        : new HttpEntity<>(request, headers);

        return restTemplate.exchange(
                url,
                httpMethod,
                entity,
                responseType,
                uriVariables
        );
    }
}
