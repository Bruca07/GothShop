export interface Product{
    id: number;
    name:string;
    img:string;
    date: Date;
    cost:string;
    inStock:boolean;
    available: boolean
    artist:Artist;  
    material:string;
    size:string;

}

export interface Artist{
    id:number;
    name:string;   
}

export interface Comment{
    id:number;
    description:string;
    author:string;
    date:Date;
    product:Product;
    score: number;

}
export interface Admin{
    id:number;
    username:string;
}