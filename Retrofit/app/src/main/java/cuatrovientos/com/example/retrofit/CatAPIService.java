package cuatrovientos.com.example.retrofit;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface CatAPIService {

    @GET("v1/breeds")
    Call<List<CatBreed>> getBreeds();

    @GET("v1/images/search")
    Call<List<CatImage>> getRandomImage(@Query("breed_id") String breedId);
}